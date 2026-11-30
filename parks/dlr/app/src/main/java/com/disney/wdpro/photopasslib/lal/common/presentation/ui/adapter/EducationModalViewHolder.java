package com.disney.wdpro.photopasslib.lal.common.presentation.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.b;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.lal.common.presentation.ui.models.LalEducationalContent;
import com.disney.wdpro.photopasslib.ui.util.TextViewExtensionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "type", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder$EducationContentType;", "getContentType", "(Ljava/lang/String;)Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder$EducationContentType;", "Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/models/LalEducationalContent;", "content", "", "bind", "(Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/models/LalEducationalContent;)V", "Landroid/view/View;", "Landroid/widget/TextView;", "contentText", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "contentImage", "Landroid/widget/ImageView;", "Companion", "EducationContentType", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EducationModalViewHolder extends RecyclerView.g0 {

    @NotNull
    public static final String CONTENT_ICON = "com.disney.lal.education.icon";

    @NotNull
    public static final String CONTENT_IMAGE = "com.disney.lal.education.image";

    @NotNull
    public static final String CONTENT_TEXT = "com.disney.lal.education.text";

    @NotNull
    private final ImageView contentImage;

    @NotNull
    private final TextView contentText;

    @NotNull
    private final View view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int layout = R.layout.lal_education_content_item;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder$Companion;", "", "<init>", "()V", "layout", "", "getLayout", "()I", "CONTENT_TEXT", "", "CONTENT_ICON", "CONTENT_IMAGE", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getLayout() {
            return EducationModalViewHolder.layout;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/common/presentation/ui/adapter/EducationModalViewHolder$EducationContentType;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT", "ICON", "IMAGE", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EducationContentType {
        TEXT,
        ICON,
        IMAGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EducationContentType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EducationContentType.values().length];
            try {
                iArr[EducationContentType.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EducationContentType.ICON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EducationContentType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EducationModalViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        view.setTag(this);
        View viewFindViewById = view.findViewById(R.id.content_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.contentText = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.content_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.contentImage = (ImageView) viewFindViewById2;
    }

    private final EducationContentType getContentType(String type) {
        int iHashCode = type.hashCode();
        if (iHashCode != -529472541) {
            if (iHashCode != -529142633) {
                if (iHashCode == 766504753 && type.equals(CONTENT_IMAGE)) {
                    return EducationContentType.IMAGE;
                }
            } else if (type.equals(CONTENT_TEXT)) {
                return EducationContentType.TEXT;
            }
        } else if (type.equals(CONTENT_ICON)) {
            return EducationContentType.ICON;
        }
        return EducationContentType.TEXT;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void bind(@NotNull LalEducationalContent content) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(content, "content");
        int i = WhenMappings.$EnumSwitchMapping$0[getContentType(content.getType()).ordinal()];
        if (i == 1) {
            this.contentText.setText(content.getText());
        } else if (i == 2) {
            TextViewExtensionsKt.setPeptasiaText(this.contentText, content.getText(), content.getColor());
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            r.g(this.contentImage, false, 0L, 3, (Object) null);
            Intrinsics.checkNotNull(b.u(this.contentImage).l(content.getSrc()).D0(this.contentImage));
        }
        this.contentText.setContentDescription(content.getAccessibility());
    }
}
