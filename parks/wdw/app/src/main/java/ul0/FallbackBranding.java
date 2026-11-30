package ul0;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tl0.SMIColorTokens;

/* JADX INFO: renamed from: ul0.d, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0016B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B'\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, d2 = {"Lul0/d;", "", "Ltl0/f;", "colorTokens", "<init>", "(Ltl0/f;)V", "Landroidx/compose/ui/graphics/i0;", "background", "confirmationText", "confirmationButton", "confirmationButtonText", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "d", "c", "e", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FallbackBranding {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long background;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long confirmationText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long confirmationButton;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long confirmationButtonText;

    /* JADX INFO: renamed from: ul0.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lul0/d$a;", "", "<init>", "()V", "Lul0/d;", "a", "(Ln1/m;I)Lul0/d;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FallbackBranding a(@Nullable m mVar, int i) {
            if (w.P()) {
                w.Y(-797802378, i, -1, "com.salesforce.android.smi.ui.internal.theme.colors.branding.FallbackBranding.Companion.defaultFallbackBranding (FallbackBranding.kt:25)");
            }
            FallbackBranding fallbackBranding = new FallbackBranding(e3.a.a(nk0.f.smi_fallback_message_background, mVar, 0), e3.a.a(nk0.f.smi_fallback_message_confirmation_text, mVar, 0), e3.a.a(nk0.f.smi_fallback_message_confirmation_button, mVar, 0), e3.a.a(nk0.f.smi_fallback_message_confirmation_button_text, mVar, 0), null);
            if (w.P()) {
                w.X();
            }
            return fallbackBranding;
        }

        private Companion() {
        }
    }

    public /* synthetic */ FallbackBranding(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getConfirmationButton() {
        return this.confirmationButton;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getConfirmationButtonText() {
        return this.confirmationButtonText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getConfirmationText() {
        return this.confirmationText;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackBranding)) {
            return false;
        }
        FallbackBranding fallbackBranding = (FallbackBranding) other;
        return i0.s(this.background, fallbackBranding.background) && i0.s(this.confirmationText, fallbackBranding.confirmationText) && i0.s(this.confirmationButton, fallbackBranding.confirmationButton) && i0.s(this.confirmationButtonText, fallbackBranding.confirmationButtonText);
    }

    public int hashCode() {
        return (((((i0.y(this.background) * 31) + i0.y(this.confirmationText)) * 31) + i0.y(this.confirmationButton)) * 31) + i0.y(this.confirmationButtonText);
    }

    @NotNull
    public String toString() {
        return "FallbackBranding(background=" + i0.z(this.background) + ", confirmationText=" + i0.z(this.confirmationText) + ", confirmationButton=" + i0.z(this.confirmationButton) + ", confirmationButtonText=" + i0.z(this.confirmationButtonText) + ")";
    }

    private FallbackBranding(long j, long j2, long j3, long j4) {
        this.background = j;
        this.confirmationText = j2;
        this.confirmationButton = j3;
        this.confirmationButtonText = j4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FallbackBranding(@NotNull SMIColorTokens sMIColorTokens) {
        this(sMIColorTokens.getBackground(), sMIColorTokens.getOnSurface(), sMIColorTokens.getSecondary(), sMIColorTokens.getOnSecondary(), null);
        Intrinsics.checkNotNullParameter(sMIColorTokens, "colorTokens");
    }
}
