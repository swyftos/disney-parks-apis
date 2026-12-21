package co.ujet.android.app.chat;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.api.lib.b;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.decoder.BitmapDecoder;
import co.ujet.android.commons.libs.graffiti.decoder.DecodeOptions;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.R;
import co.ujet.android.ui.extensions.ViewExtensionsKt;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.textview.AutoResizeTextView;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.widgets.UjetProgressBar;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/ChatMediaUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChatMediaUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatMediaUtil.kt\nco/ujet/android/app/chat/ChatMediaUtil\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,593:1\n315#2:594\n329#2,4:595\n316#2:599\n315#2:600\n329#2,4:601\n316#2:605\n315#2:606\n329#2,4:607\n316#2:611\n315#2:612\n329#2,4:613\n316#2:617\n1#3:618\n*S KotlinDebug\n*F\n+ 1 ChatMediaUtil.kt\nco/ujet/android/app/chat/ChatMediaUtil\n*L\n163#1:594\n163#1:595,4\n163#1:599\n281#1:600\n281#1:601,4\n281#1:605\n312#1:606\n312#1:607,4\n312#1:611\n446#1:612\n446#1:613,4\n446#1:617\n*E\n"})
public final class ChatMediaUtil {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaFile.Type.values().length];
            try {
                iArr[MediaFile.Type.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaFile.Type.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final int a(BitmapFactory.Options options, Integer num, Integer num2) {
        Pair pair = TuplesKt.to(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        if (num == null || num2 == null) {
            return 1;
        }
        if (iIntValue <= num2.intValue() && iIntValue2 <= num.intValue()) {
            return 1;
        }
        int iRoundToInt = MathKt.roundToInt(iIntValue / num2.intValue());
        int iRoundToInt2 = MathKt.roundToInt(iIntValue2 / num.intValue());
        return iRoundToInt < iRoundToInt2 ? iRoundToInt : iRoundToInt2;
    }

    public static void b(ImageView imageView, UjetStyle ujetStyle) {
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ujet_channel_button_stroke);
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.ujet_download_attachment_icon_corner_radius);
        imageView.setBackground(DesignUtil.getStateListDrawable(DesignUtil.createRoundedRectangleDrawable(ujetStyle.getPrimaryBackgroundColor(), ujetStyle.getPickerSeparatorColor(), dimensionPixelSize, dimensionPixelSize2), DesignUtil.createRoundedRectangleDrawable(ujetStyle.getTextFocusBackgroundColor(), ujetStyle.getPickerSeparatorColor(), dimensionPixelSize, dimensionPixelSize2)));
        imageView.setImageResource(R.drawable.ujet_download_attachment_icon);
        int color = ContextCompat.getColor(context, ujetStyle.isDarkModeEnabled() ? R.color.ujet_attachment_download_icon_dark : R.color.ujet_attachment_download_icon);
        imageView.setImageTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{ColorUtils.setAlphaComponent(color, 76), color}));
        int iDpToPx = (int) DesignUtil.dpToPx(context, 10);
        imageView.setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = -2;
        layoutParams.height = -2;
        imageView.setLayoutParams(layoutParams);
    }

    public static final void c(ImageView imageView, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(imageView, "$attachmentView");
        Intrinsics.checkNotNullParameter(ujetStyle, "$ujetStyle");
        b(imageView, ujetStyle);
    }

    public static final Bitmap a(File file, int i, int i2) throws IOException {
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(file, new Size(i, i2), null);
        if (bitmapCreateVideoThumbnail != null) {
            return Bitmap.createScaledBitmap(bitmapCreateVideoThumbnail, i, i2, true);
        }
        return null;
    }

    public static final Pair a(Context context, MediaFile.Type type) {
        if ((type == null ? -1 : WhenMappings.a[type.ordinal()]) == 1) {
            if (Degrees.a(Degrees.a(context))) {
                return new Pair(Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.4704d)), Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.4704d)));
            }
            return new Pair(Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.3815d)), Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.4769d)));
        }
        if (Degrees.a(Degrees.a(context))) {
            return new Pair(Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.4704d)), Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.2639d)));
        }
        return new Pair(Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.3815d)), Integer.valueOf((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.4769d)));
    }

    public static String a(String str, int i, TextView textView) {
        String string;
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(textView, "textView");
        String strSubstringAfterLast = StringsKt.substringAfterLast(str, '.', "");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default(str, strSubstringAfterLast, 0, false, 6, (Object) null);
        int i2 = iLastIndexOf$default - 1;
        String strSubstring = str.substring(iLastIndexOf$default - 2, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(0, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        float f = i;
        if (textView.getPaint().measureText(str) <= f) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strSubstring2);
        while (true) {
            sb.append(AutoResizeTextView.ELLIPSIS);
            sb.append(strSubstring);
            sb.append(strSubstringAfterLast);
            string = sb.toString();
            if (textView.getPaint().measureText(string) <= f || strSubstring2.length() <= 0) {
                break;
            }
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb = new StringBuilder();
            sb.append(strSubstring2);
        }
        return string;
    }

    public static String a(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long minutes = timeUnit.toMinutes(j);
        long seconds = timeUnit.toSeconds(j);
        String str = minutes >= 10 ? "%02d:%02d" : "%01d:%02d";
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return b.a(new Object[]{Long.valueOf(minutes), Long.valueOf(seconds - TimeUnit.MINUTES.toSeconds(minutes))}, 2, Locale.getDefault(), str, "format(...)");
    }

    public static int a(Context context, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "mediaFiles");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "context.resources.displayMetrics");
        int i = displayMetrics.widthPixels;
        int size = arrayList.size() < 3 ? arrayList.size() % 3 : 3;
        int iDpToPx = ((int) DesignUtil.dpToPx(context, 10)) * size;
        int iDpToPx2 = (int) DesignUtil.dpToPx(context, 28);
        return Degrees.a(Degrees.a(context)) ? (context.getResources().getDisplayMetrics().heightPixels / 2) - iDpToPx2 : (i - (((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.087d)) + ((((int) DesignUtil.dpToPx(context, 18)) + iDpToPx2) + iDpToPx))) / size;
    }

    public static String a(Context context, File file) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(context, Uri.fromFile(file));
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            return a(strExtractMetadata != null ? Long.parseLong(strExtractMetadata) : 0L);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    public static void a(View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        ImageView imageView = (ImageView) view.findViewById(co.ujet.android.R.id.download_attachment_icon);
        UjetProgressBar ujetProgressBar = (UjetProgressBar) view.findViewById(co.ujet.android.R.id.progressBar);
        if (imageView != null) {
            ViewExtensionsKt.setVisibility(imageView, true, 0, 8);
        }
        if (ujetProgressBar != null) {
            ViewExtensionsKt.setVisibility(ujetProgressBar, false, 0, 8);
        }
    }

    public static void a(ImageView imageView, UjetStyle ujetStyle, final Function0 function0) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(function0, "onDownloadIconClicked");
        if (imageView != null) {
            b(imageView, ujetStyle);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.ChatMediaUtil$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatMediaUtil.a(function0, view);
                }
            });
        }
    }

    public static final void a(Function0 function0, View view) {
        Intrinsics.checkNotNullParameter(function0, "$onDownloadIconClicked");
        function0.invoke();
    }

    public static void a(Context context, LifecycleOwner lifecycleOwner, ArrayList arrayList, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(arrayList, "mediaFiles");
        Intrinsics.checkNotNullParameter(function1, "onBitmapReady");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new ChatMediaUtil$loadBitmapFromCacheFile$1(arrayList, function1, context, null), 3, (Object) null);
    }

    public static void a(View view, int i, ChatAdapter.ChatItemClickListener chatItemClickListener, ArrayList arrayList, int i2, String str) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(arrayList, "mediaFiles");
        Intrinsics.checkNotNullParameter(str, "mediaType");
        UjetProgressBar ujetProgressBar = (UjetProgressBar) view.findViewById(co.ujet.android.R.id.progressBar);
        if (ujetProgressBar != null) {
            ujetProgressBar.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(i, BlendModeCompat.SRC_IN));
        } else {
            ujetProgressBar = null;
        }
        ImageView imageView = (ImageView) view.findViewById(co.ujet.android.R.id.download_attachment_icon);
        if (imageView != null) {
            ViewExtensionsKt.setVisibility(imageView, false, 0, 8);
        }
        if (ujetProgressBar != null) {
            ViewExtensionsKt.setVisibility(ujetProgressBar, true, 0, 8);
        }
        if (chatItemClickListener != null) {
            chatItemClickListener.a(arrayList, i2, str);
        }
    }

    public static void a(final ImageView imageView, final UjetStyle ujetStyle, boolean z) {
        int i;
        if (imageView != null) {
            imageView.getContext();
            imageView.setImageTintList(null);
            imageView.setBackground(null);
            imageView.setImageResource(0);
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            imageView.setPadding(0, 0, 0, 0);
            if (z && ujetStyle.isDarkModeEnabled()) {
                i = co.ujet.android.R.drawable.ujet_download_attachment_success_dark;
            } else if (z) {
                i = co.ujet.android.R.drawable.ujet_download_attachment_success;
            } else {
                i = ujetStyle.isDarkModeEnabled() ? co.ujet.android.R.drawable.ujet_download_attachment_error_dark : co.ujet.android.R.drawable.ujet_download_attachment_error;
            }
            imageView.setImageResource(i);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = width;
            layoutParams.height = height;
            imageView.setLayoutParams(layoutParams);
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.app.chat.ChatMediaUtil$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMediaUtil.c(imageView, ujetStyle);
                }
            }, 3000L);
        }
    }

    public static void a(AttachmentsAdapter.ImageViewHolder imageViewHolder, MediaFile mediaFile, Bitmap bitmap, float f, int i, TextView textView, boolean z, int i2, boolean z2) {
        Unit unit;
        String string;
        int i3;
        Object obj;
        TextView textView2;
        TextView textView3;
        String str;
        String string2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        Intrinsics.checkNotNullParameter(imageViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        TextView textView4 = textView;
        Intrinsics.checkNotNullParameter(textView4, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        ImageView imageView = imageViewHolder.a;
        if (imageView != null) {
            Context context = imageView.getContext();
            if (bitmap != null) {
                Pair pair = z ? new Pair(Integer.valueOf(i2), Integer.valueOf(i2)) : new Pair(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = iIntValue2;
                layoutParams.width = iIntValue;
                imageView.setLayoutParams(layoutParams);
                BitmapDecoder bitmapDecoder = new BitmapDecoder(new DecodeOptions());
                imageView.setImageBitmap(z ? bitmapDecoder.getRoundedCornerBitmap(bitmap, (int) f) : bitmapDecoder.getBitmapWithLimitedRoundedCorners(bitmap, f));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                MediaFile.Type type = mediaFile.getType();
                int i5 = type == null ? -1 : WhenMappings.a[type.ordinal()];
                if (i5 != 1) {
                    i4 = i5 != 2 ? 0 : co.ujet.android.commons.R.drawable.ujet_file_video;
                } else {
                    i4 = co.ujet.android.commons.R.drawable.ujet_file_image;
                }
                if (i4 != 0) {
                    if (type != null) {
                        Pair pair2 = z ? new Pair(Integer.valueOf(i2), Integer.valueOf(i2)) : new Pair(480, 270);
                        int iIntValue3 = ((Number) pair2.component1()).intValue();
                        int iIntValue4 = ((Number) pair2.component2()).intValue();
                        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams2.height = iIntValue4;
                        layoutParams2.width = iIntValue3;
                        imageView.setLayoutParams(layoutParams2);
                    }
                    imageViewHolder.a.setScaleType(ImageView.ScaleType.FIT_XY);
                    imageView.setImageResource(i4);
                }
            }
            imageView.setContentDescription(mediaFile.getFilename());
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            String string3 = context.getString(co.ujet.android.R.string.ujet_chat_human_agent);
            View view = ((RecyclerView.ViewHolder) imageViewHolder).itemView;
            if (z2) {
                string2 = context.getString(co.ujet.android.R.string.ujet_chat_type_video);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_chat_human_agent)");
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_type_video)");
                i3 = 1460;
                obj = null;
                textView2 = null;
                textView3 = null;
                str = null;
                string = null;
                z3 = false;
                z4 = true;
                z5 = false;
                z6 = true;
            } else {
                string = context.getString(co.ujet.android.R.string.ujet_chat_type_image);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_chat_human_agent)");
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_type_image)");
                i3 = 1652;
                obj = null;
                textView2 = null;
                textView3 = null;
                str = null;
                string2 = null;
                z3 = true;
                z4 = false;
                z5 = false;
                z6 = true;
                textView4 = textView;
            }
            accessibilityUtil.addChatUserRole(string3, view, (976 & 4) != 0 ? null : textView2, textView4, (976 & 16) != 0 ? null : textView3, (976 & 32) != 0 ? "" : str, (976 & 64) != 0 ? "" : string2, (976 & 128) != 0 ? "" : string, (976 & 256) != 0 ? false : z3, (976 & 512) != 0 ? false : z4, (976 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : z5, (976 & 2048) != 0 ? false : z6, i);
        }
    }

    public static void a(RecyclerView recyclerView, ArrayList arrayList, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(arrayList, "mediaFiles");
        int size = arrayList.size();
        int i2 = size >= 3 ? 3 : size % 3;
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "recyclerView.context");
        int iDpToPx = (int) DesignUtil.dpToPx(context, 10);
        int i3 = iDpToPx * i2;
        int i4 = (size + 2) / 3;
        int i5 = (i4 - 1) * iDpToPx;
        if (size <= 1) {
            if (size == 1) {
                a(recyclerView, 480, 480);
            }
        } else {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (i2 * i) + i3;
            }
            if (layoutParams != null) {
                layoutParams.height = (i * i4) + i5;
            }
            recyclerView.setLayoutParams(layoutParams);
        }
    }

    public static void a(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Context context = recyclerView.getContext();
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int iDpToPx = (int) DesignUtil.dpToPx(context, 10);
        int iDpToPx2 = ((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.087d)) + ((int) DesignUtil.dpToPx(context, 28)) + ((int) DesignUtil.dpToPx(context, 18)) + iDpToPx;
        if (i3 - (iDpToPx2 + i) < 0) {
            i = i3 - iDpToPx2;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        layoutParams.width = i + iDpToPx;
        layoutParams.height = i2;
        recyclerView.setLayoutParams(layoutParams);
    }
}
