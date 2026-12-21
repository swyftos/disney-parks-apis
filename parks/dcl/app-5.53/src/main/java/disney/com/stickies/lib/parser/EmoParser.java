package disney.com.stickies.lib.parser;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import disney.com.stickies.lib.beans.Category;
import disney.com.stickies.lib.beans.Emo;
import disney.com.stickies.lib.beans.EmoLibrary;
import disney.com.stickies.lib.util.CenteredImageSpan;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class EmoParser {
    private static final Object LOCK = new Object();
    private static EmoParser emoInstance;
    private final Context context;
    private EmoLibrary emoLibrary;
    private Pattern pattern;
    private StringBuilder patternString = new StringBuilder();
    private Map<String, Bitmap> emoToBitMap = new HashMap();

    public static EmoParser getEmoInstance() {
        EmoParser emoParser = emoInstance;
        if (emoParser != null) {
            return emoParser;
        }
        throw new IllegalStateException("Initialize EmoParser first - EmoParser.init(...)");
    }

    public static void init(Context context, EmoLibrary emoLibrary) {
        synchronized (LOCK) {
            try {
                if (emoInstance == null) {
                    emoInstance = new EmoParser(context, emoLibrary);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private EmoParser(Context context, EmoLibrary emoLibrary) {
        this.context = context;
        this.emoLibrary = emoLibrary;
        buildPattern();
    }

    public SpannableString getSpannable(Emo emo, float f, int i) {
        Bitmap bitmapAddEmoToMap;
        SpannableString spannableString = new SpannableString(emo.getCode());
        if (this.emoToBitMap.containsKey(emo.getCode())) {
            bitmapAddEmoToMap = this.emoToBitMap.get(emo.getCode());
        } else {
            bitmapAddEmoToMap = getEmoInstance().addEmoToMap(emo);
        }
        if (bitmapAddEmoToMap != null) {
            spannableString.setSpan(new ImageSpan(this.context, getScaledBitmap(bitmapAddEmoToMap, f), i), 0, emo.getCode().length(), 33);
            return spannableString;
        }
        return new SpannableString("");
    }

    private Bitmap addEmoToMap(Emo emo) {
        Bitmap bitMap = getBitMap(this.context.getFilesDir() + "/" + emo.getUrl());
        this.emoToBitMap.put(emo.getCode(), bitMap);
        return bitMap;
    }

    private Bitmap getBitMap(String str) {
        return BitmapFactoryInstrumentation.decodeFile(str);
    }

    private void buildPattern() {
        this.patternString = new StringBuilder();
        EmoLibrary emoLibrary = this.emoLibrary;
        if (emoLibrary != null) {
            if (emoLibrary.getCategories() != null) {
                this.patternString.append('(');
                for (Category category : this.emoLibrary.getCategories()) {
                    if (category.getEmos() != null) {
                        for (Emo emo : category.getEmos()) {
                            emo.setCategory(category);
                            this.patternString.append(Pattern.quote(emo.getCode()));
                            this.patternString.append('|');
                        }
                    }
                }
            }
            StringBuilder sb = this.patternString;
            sb.replace(sb.length() - 1, this.patternString.length(), ")");
            this.pattern = Pattern.compile(this.patternString.toString());
        }
    }

    public CharSequence addEmoSpans(CharSequence charSequence, float f) {
        Bitmap bitmapAddEmoToMap;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Matcher matcher = this.pattern.matcher(charSequence.toString().toLowerCase());
        while (matcher.find()) {
            if (this.emoToBitMap.containsKey(matcher.group())) {
                bitmapAddEmoToMap = this.emoToBitMap.get(matcher.group());
            } else {
                bitmapAddEmoToMap = addEmoToMap(findEmoById(matcher.group()));
            }
            if (bitmapAddEmoToMap != null) {
                spannableStringBuilder.setSpan(getCenteredImageSpan(bitmapAddEmoToMap, f), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    public ImageSpan getImageSpanFromText(CharSequence charSequence, float f) {
        Bitmap bitmapAddEmoToMap;
        new SpannableStringBuilder(charSequence);
        Matcher matcher = this.pattern.matcher(charSequence.toString().toLowerCase());
        while (matcher.find()) {
            if (this.emoToBitMap.containsKey(matcher.group())) {
                bitmapAddEmoToMap = this.emoToBitMap.get(matcher.group());
            } else {
                bitmapAddEmoToMap = addEmoToMap(findEmoById(matcher.group()));
            }
            if (bitmapAddEmoToMap != null) {
                return getCenteredImageSpan(bitmapAddEmoToMap, f);
            }
        }
        return null;
    }

    public List<Emo> findEmosInCharSequence(CharSequence charSequence) {
        String lowerCase = charSequence.toString().toLowerCase();
        LinkedList linkedList = new LinkedList();
        Pattern pattern = this.pattern;
        if (pattern != null) {
            Matcher matcher = pattern.matcher(lowerCase);
            while (matcher.find()) {
                linkedList.add(findEmoById(matcher.group()));
            }
        }
        return linkedList;
    }

    public boolean hasEmosInCharSequence(CharSequence charSequence) {
        String lowerCase = charSequence.toString().toLowerCase();
        Pattern pattern = this.pattern;
        return pattern != null && pattern.matcher(lowerCase).find();
    }

    public SpannableString getSpannable(Category category, boolean z) {
        Bitmap bitmapFindCachedBitMap;
        SpannableString spannableString = new SpannableString(category.getId());
        if (this.emoToBitMap == null) {
            this.emoToBitMap = new HashMap();
        }
        if (z) {
            bitmapFindCachedBitMap = findCachedBitMap(category.getId() + "-tap", category.getSelectedUrl());
        } else {
            bitmapFindCachedBitMap = findCachedBitMap(category.getId(), category.getUrl());
        }
        if (bitmapFindCachedBitMap != null) {
            spannableString.setSpan(new ImageSpan(this.context, bitmapFindCachedBitMap, 1), 0, category.getId().length(), 33);
            return spannableString;
        }
        return new SpannableString("");
    }

    public Bitmap findCachedBitMap(String str, String str2) {
        if (this.emoToBitMap.get(str) != null) {
            return this.emoToBitMap.get(str);
        }
        Bitmap bitMap = getBitMap(this.context.getFilesDir() + File.separator + str2);
        if (bitMap != null) {
            this.emoToBitMap.put(str, bitMap);
        }
        return bitMap;
    }

    public Emo findEmoById(String str) {
        if (this.emoLibrary.getCategories() == null) {
            return null;
        }
        for (Category category : this.emoLibrary.getCategories()) {
            if (category.getEmos() != null) {
                for (Emo emo : category.getEmos()) {
                    if (emo.getCode().equals(str)) {
                        return emo;
                    }
                }
            }
        }
        return null;
    }

    private CenteredImageSpan getCenteredImageSpan(Bitmap bitmap, float f) {
        return new CenteredImageSpan(this.context, getScaledBitmap(bitmap, f));
    }

    private Bitmap getScaledBitmap(Bitmap bitmap, float f) {
        return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f), (int) (bitmap.getHeight() * f), true);
    }
}
