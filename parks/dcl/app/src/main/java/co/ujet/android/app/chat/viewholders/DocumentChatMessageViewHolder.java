package co.ujet.android.app.chat.viewholders;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.app.chat.ChatMediaUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.chat.message.DocumentChatMessage;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/DocumentChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class DocumentChatMessageViewHolder extends ChatMessageViewHolder {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaFile.Type.values().length];
            try {
                iArr[MediaFile.Type.Audio.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaFile.Type.Doc.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaFile.Type.Excel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaFile.Type.PDF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaFile.Type.PPT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MediaFile.Type.Video.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MediaFile.Type.TXT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MediaFile.Type.CSV.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentChatMessageViewHolder(ChatAdapterInteractor adapter, FragmentActivity activity, UjetStyle ujetStyle, View itemView) {
        super(adapter, activity, ujetStyle, itemView);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void a(View view, final DocumentChatMessage message, String str, boolean z, boolean z2, boolean z3, Function0 onDownloadIconClicked) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onDownloadIconClicked, "onDownloadIconClicked");
        View viewFindViewById = view.findViewById(R.id.document_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.document_container)");
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.DocumentChatMessageViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DocumentChatMessageViewHolder.a(this.f$0, message, view2);
            }
        });
        final TextView textView = (TextView) view.findViewById(R.id.file_name);
        if (textView != null) {
            textView.setText(message.getMediaFile().getFilename());
            textView.setTextColor(this.e.getRemoteMessageTextColor());
            UjetViewStyler.overrideTypeface(this.e, textView);
            textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.app.chat.viewholders.DocumentChatMessageViewHolder$setupDocumentViewCommonAttributes$3$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    String strA;
                    textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    String filename = message.getMediaFile().getFilename();
                    if (filename != null) {
                        TextView textView2 = textView;
                        strA = ChatMediaUtil.a(filename, textView2.getWidth(), textView2);
                    } else {
                        strA = null;
                    }
                    textView.setText(strA);
                }
            });
        }
        a(view, message, z3);
        View viewFindViewById2 = view.findViewById(R.id.file_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.file_icon)");
        ImageView imageView = (ImageView) viewFindViewById2;
        MediaFile.Type type = message.getMediaFile().getType();
        switch (type == null ? -1 : WhenMappings.a[type.ordinal()]) {
            case 1:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_audio_icon : co.ujet.android.ui.R.color.ujet_document_audio_icon_dark;
                break;
            case 2:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_word_icon : co.ujet.android.ui.R.color.ujet_document_word_icon_dark;
                break;
            case 3:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_excel_icon : co.ujet.android.ui.R.color.ujet_document_excel_icon_dark;
                break;
            case 4:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_pdf_icon : co.ujet.android.ui.R.color.ujet_document_pdf_icon_dark;
                break;
            case 5:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_power_point_icon : co.ujet.android.ui.R.color.ujet_document_power_point_icon_dark;
                break;
            case 6:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_video_icon : co.ujet.android.ui.R.color.ujet_document_video_icon_dark;
                break;
            case 7:
            case 8:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_text_icon : co.ujet.android.ui.R.color.ujet_document_text_icon_dark;
                break;
            default:
                i = !this.e.isDarkModeEnabled() ? co.ujet.android.ui.R.color.ujet_document_generic_icon : co.ujet.android.ui.R.color.ujet_document_generic_icon_dark;
                break;
        }
        int color = ContextCompat.getColor(this.d, i);
        imageView.setImageTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{ColorUtils.setAlphaComponent(color, 76), color}));
        imageView.setImageResource(message.getThumbnail());
        ChatMediaUtil.a((ImageView) view.findViewById(R.id.download_attachment_icon), this.e, onDownloadIconClicked);
        a(view, str, z2, z);
    }

    public static final void a(DocumentChatMessageViewHolder this$0, DocumentChatMessage message, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(message, "$message");
        this$0.a(message.getMediaFile());
    }
}
