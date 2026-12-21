package disney.com.stickies.lib;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import disney.com.stickies.lib.beans.Emo;
import disney.com.stickies.lib.beans.EmoLibrary;
import disney.com.stickies.lib.parser.EmoParser;
import disney.com.stickies.lib.util.EmoLibraryLoader;
import disney.com.stickies.lib.util.ZipHelper;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EmoMain {
    private static EmoMain emoMainInstance;
    private Context context;
    private EmoLibrary emoLibrary = null;

    public interface OnUnzipListener {
        void onUnzipFailure();

        void onUnzipSuccess();
    }

    private EmoMain() {
    }

    public static EmoMain getEmoMainInstance() {
        if (emoMainInstance == null) {
            emoMainInstance = new EmoMain();
        }
        return emoMainInstance;
    }

    public static void init(Context context, String str, OnUnzipListener onUnzipListener) {
        getEmoMainInstance().context = context;
        String savedConfiguration = EmoLibraryLoader.getSavedConfiguration(context);
        if (savedConfiguration != null) {
            getEmoMainInstance().emoLibrary = EmoLibraryLoader.getLibraryObject(savedConfiguration);
            EmoParser.init(getEmoMainInstance().context, getEmoMainInstance().emoLibrary);
            return;
        }
        float f = context.getResources().getDisplayMetrics().density;
        StringBuilder sb = new StringBuilder("sticky");
        String str2 = File.separator;
        sb.append(str2);
        if (f <= 1.0f) {
            sb.append("mdpi");
        } else if (f <= 1.5f) {
            sb.append("hdpi");
        } else if (f <= 2.0f) {
            sb.append("xhdpi");
        } else if (f <= 3.0f) {
            sb.append("xxhdpi");
        } else {
            sb.append("xxxhdpi");
        }
        sb.append(str2);
        sb.append(str);
        try {
            new Thread(ZipHelper.getZipHelperInstance(context, context.getAssets().open(sb.toString()), new ZipHandler(onUnzipListener))).start();
        } catch (IOException unused) {
            if (onUnzipListener != null) {
                onUnzipListener.onUnzipFailure();
            }
        }
    }

    private static class ZipHandler extends Handler {
        private OnUnzipListener onUnzipListener;

        public ZipHandler(OnUnzipListener onUnzipListener) {
            this.onUnzipListener = onUnzipListener;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            OnUnzipListener onUnzipListener;
            int i = message.what;
            if (i == 0) {
                EmoMain.getEmoMainInstance().emoLibrary = EmoLibraryLoader.readFromFile(EmoMain.getEmoMainInstance().context, "sticky-config-final.json");
                EmoParser.init(EmoMain.getEmoMainInstance().context, EmoMain.getEmoMainInstance().emoLibrary);
                OnUnzipListener onUnzipListener2 = this.onUnzipListener;
                if (onUnzipListener2 != null) {
                    onUnzipListener2.onUnzipSuccess();
                }
            } else if (i == 1 && (onUnzipListener = this.onUnzipListener) != null) {
                onUnzipListener.onUnzipFailure();
            }
            this.onUnzipListener = null;
        }
    }

    public static boolean isInitialized() {
        try {
            return EmoParser.getEmoInstance() != null;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public static CharSequence emoCodeToCharSequence(CharSequence charSequence, float f) throws EmoMainNotInitializedException {
        if (isInitialized()) {
            return EmoParser.getEmoInstance().addEmoSpans(charSequence, f);
        }
        throw new EmoMainNotInitializedException();
    }

    public static List<Emo> findEmosInCharSequence(CharSequence charSequence) throws EmoMainNotInitializedException {
        if (isInitialized()) {
            return EmoParser.getEmoInstance().findEmosInCharSequence(charSequence);
        }
        throw new EmoMainNotInitializedException();
    }

    public static boolean hasEmosInCharSequence(CharSequence charSequence) throws EmoMainNotInitializedException {
        if (isInitialized()) {
            return EmoParser.getEmoInstance().hasEmosInCharSequence(charSequence);
        }
        throw new EmoMainNotInitializedException();
    }

    public EmoLibrary getLibraryObject() {
        return this.emoLibrary;
    }
}
