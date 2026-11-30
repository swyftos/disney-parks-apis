package rk0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qk0.SMIColorTokens;

/* JADX INFO: renamed from: rk0.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 42\u00020\u0001:\u0001\"B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0087\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b-\u0010%R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b.\u0010%R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b/\u0010%R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b0\u0010%R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b1\u0010%R\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b2\u0010%R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b*\u0010%R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b(\u0010%R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b,\u0010%R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b\"\u0010%R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010#\u001a\u0004\b3\u0010%¨\u00065"}, d2 = {"Lrk0/g;", "", "Lqk0/f;", "colorTokens", "<init>", "(Lqk0/f;)V", "Landroidx/compose/ui/graphics/i0;", "inputBar", "inputBackground", "inputPlaceholder", "highlightBorderAgent", "highlightBorderUser", "historyHeader", "historyText", "historyDismiss", "resultText", "resultTimestamp", "emptyIcon", "emptyHeader", "emptyText", "avatarIconForeground", "avatarIconBackground", "urlText", "(JJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "l", "()J", "b", "k", "c", "m", "d", "f", "e", "g", "i", "j", "h", "n", "o", "p", "q", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MessageSearchBranding {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long inputBar;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long inputBackground;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long inputPlaceholder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long highlightBorderAgent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long highlightBorderUser;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long historyHeader;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final long historyText;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final long historyDismiss;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final long resultText;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final long resultTimestamp;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final long emptyIcon;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final long emptyHeader;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final long emptyText;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final long avatarIconForeground;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final long avatarIconBackground;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final long urlText;

    /* JADX INFO: renamed from: rk0.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lrk0/g$a;", "", "<init>", "()V", "Lrk0/g;", "a", "(Landroidx/compose/runtime/Composer;I)Lrk0/g;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MessageSearchBranding a(Composer composer, int i) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1705477988, i, -1, "com.salesforce.android.smi.ui.internal.theme.colors.branding.MessageSearchBranding.Companion.defaultMessageSearchBranding (MessageSearchBranding.kt:48)");
            }
            MessageSearchBranding messageSearchBranding = new MessageSearchBranding(b3.a.a(kj0.f.G1, composer, 0), b3.a.a(kj0.f.F1, composer, 0), b3.a.a(kj0.f.H1, composer, 0), b3.a.a(kj0.f.A1, composer, 0), b3.a.a(kj0.f.B1, composer, 0), b3.a.a(kj0.f.D1, composer, 0), b3.a.a(kj0.f.E1, composer, 0), b3.a.a(kj0.f.C1, composer, 0), b3.a.a(kj0.f.I1, composer, 0), b3.a.a(kj0.f.J1, composer, 0), b3.a.a(kj0.f.y1, composer, 0), b3.a.a(kj0.f.x1, composer, 0), b3.a.a(kj0.f.z1, composer, 0), b3.a.a(kj0.f.w1, composer, 0), b3.a.a(kj0.f.v1, composer, 0), b3.a.a(kj0.f.K1, composer, 0), null);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return messageSearchBranding;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MessageSearchBranding(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAvatarIconBackground() {
        return this.avatarIconBackground;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAvatarIconForeground() {
        return this.avatarIconForeground;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getEmptyHeader() {
        return this.emptyHeader;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getEmptyIcon() {
        return this.emptyIcon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getEmptyText() {
        return this.emptyText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageSearchBranding)) {
            return false;
        }
        MessageSearchBranding messageSearchBranding = (MessageSearchBranding) other;
        return i0.r(this.inputBar, messageSearchBranding.inputBar) && i0.r(this.inputBackground, messageSearchBranding.inputBackground) && i0.r(this.inputPlaceholder, messageSearchBranding.inputPlaceholder) && i0.r(this.highlightBorderAgent, messageSearchBranding.highlightBorderAgent) && i0.r(this.highlightBorderUser, messageSearchBranding.highlightBorderUser) && i0.r(this.historyHeader, messageSearchBranding.historyHeader) && i0.r(this.historyText, messageSearchBranding.historyText) && i0.r(this.historyDismiss, messageSearchBranding.historyDismiss) && i0.r(this.resultText, messageSearchBranding.resultText) && i0.r(this.resultTimestamp, messageSearchBranding.resultTimestamp) && i0.r(this.emptyIcon, messageSearchBranding.emptyIcon) && i0.r(this.emptyHeader, messageSearchBranding.emptyHeader) && i0.r(this.emptyText, messageSearchBranding.emptyText) && i0.r(this.avatarIconForeground, messageSearchBranding.avatarIconForeground) && i0.r(this.avatarIconBackground, messageSearchBranding.avatarIconBackground) && i0.r(this.urlText, messageSearchBranding.urlText);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getHighlightBorderAgent() {
        return this.highlightBorderAgent;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getHighlightBorderUser() {
        return this.highlightBorderUser;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getHistoryDismiss() {
        return this.historyDismiss;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((i0.x(this.inputBar) * 31) + i0.x(this.inputBackground)) * 31) + i0.x(this.inputPlaceholder)) * 31) + i0.x(this.highlightBorderAgent)) * 31) + i0.x(this.highlightBorderUser)) * 31) + i0.x(this.historyHeader)) * 31) + i0.x(this.historyText)) * 31) + i0.x(this.historyDismiss)) * 31) + i0.x(this.resultText)) * 31) + i0.x(this.resultTimestamp)) * 31) + i0.x(this.emptyIcon)) * 31) + i0.x(this.emptyHeader)) * 31) + i0.x(this.emptyText)) * 31) + i0.x(this.avatarIconForeground)) * 31) + i0.x(this.avatarIconBackground)) * 31) + i0.x(this.urlText);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getHistoryHeader() {
        return this.historyHeader;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getHistoryText() {
        return this.historyText;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getInputBackground() {
        return this.inputBackground;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getInputBar() {
        return this.inputBar;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getInputPlaceholder() {
        return this.inputPlaceholder;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getResultText() {
        return this.resultText;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getResultTimestamp() {
        return this.resultTimestamp;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getUrlText() {
        return this.urlText;
    }

    public String toString() {
        return "MessageSearchBranding(inputBar=" + i0.y(this.inputBar) + ", inputBackground=" + i0.y(this.inputBackground) + ", inputPlaceholder=" + i0.y(this.inputPlaceholder) + ", highlightBorderAgent=" + i0.y(this.highlightBorderAgent) + ", highlightBorderUser=" + i0.y(this.highlightBorderUser) + ", historyHeader=" + i0.y(this.historyHeader) + ", historyText=" + i0.y(this.historyText) + ", historyDismiss=" + i0.y(this.historyDismiss) + ", resultText=" + i0.y(this.resultText) + ", resultTimestamp=" + i0.y(this.resultTimestamp) + ", emptyIcon=" + i0.y(this.emptyIcon) + ", emptyHeader=" + i0.y(this.emptyHeader) + ", emptyText=" + i0.y(this.emptyText) + ", avatarIconForeground=" + i0.y(this.avatarIconForeground) + ", avatarIconBackground=" + i0.y(this.avatarIconBackground) + ", urlText=" + i0.y(this.urlText) + ")";
    }

    private MessageSearchBranding(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.inputBar = j;
        this.inputBackground = j2;
        this.inputPlaceholder = j3;
        this.highlightBorderAgent = j4;
        this.highlightBorderUser = j5;
        this.historyHeader = j6;
        this.historyText = j7;
        this.historyDismiss = j8;
        this.resultText = j9;
        this.resultTimestamp = j10;
        this.emptyIcon = j11;
        this.emptyHeader = j12;
        this.emptyText = j13;
        this.avatarIconForeground = j14;
        this.avatarIconBackground = j15;
        this.urlText = j16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MessageSearchBranding(SMIColorTokens sMIColorTokens) {
        this(sMIColorTokens.getOnBackgroundSemiTransparent(), sMIColorTokens.getSurface(), sMIColorTokens.getOnBackground(), sMIColorTokens.getHighlight(), sMIColorTokens.getHighlight(), sMIColorTokens.getOnSurface(), sMIColorTokens.getOnSurface(), sMIColorTokens.getOnSurface(), sMIColorTokens.getOnSurface(), sMIColorTokens.getOnBackground(), sMIColorTokens.getOnSurface(), sMIColorTokens.getOnSurface(), sMIColorTokens.getOnSurface(), sMIColorTokens.getOnSurface(), sMIColorTokens.getSurface(), sMIColorTokens.getSecondary(), null);
        Intrinsics.checkNotNullParameter(sMIColorTokens, "colorTokens");
    }
}
