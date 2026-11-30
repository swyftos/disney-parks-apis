package dr;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.disney.wdpro.commons.utils.LinkWithoutUnderline;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeFullScreenErrorState;
import wq.HawkeyeTextWithIcon;
import yq.DeepLinkDestination;

/* JADX INFO: renamed from: dr.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001:\b7BE-?<4'B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u00102R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u00105R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b6\u00102R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b7\u00102R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b8\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u00109\u001a\u0004\b<\u0010;R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u00109\u001a\u0004\b=\u0010;R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Ldr/a;", StringUtils.EMPTY, "Ldr/a$a;", "assign", "Ldr/a$h;", "reassign", "Ldr/a$e;", "linkAnotherTicketOrPassCta", "removeIconLabelCta", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "updateAdmissionButtonText", "Ldr/a$f;", "primaryCtaContent", "secondaryCtaContent", "loadingMessage", "removalLoadingMessage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "ticketIconAsset", "passIconAsset", "specialEventIconAsset", "Ldr/a$c;", "disclaimer", "Ldr/a$b;", "completionMessages", "Ldr/a$d;", "errorsStates", "<init>", "(Ldr/a$a;Ldr/a$h;Ldr/a$e;Ldr/a$e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ldr/a$f;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ldr/a$c;Ldr/a$b;Ldr/a$d;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ldr/a$a;", "a", "()Ldr/a$a;", "Ldr/a$h;", "i", "()Ldr/a$h;", "Ldr/a$e;", "e", "()Ldr/a$e;", "k", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getUpdateAdmissionButtonText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ldr/a$f;", "h", "()Ldr/a$f;", "l", "f", "j", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "n", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "g", "m", "Ldr/a$c;", "c", "()Ldr/a$c;", "Ldr/a$b;", "b", "()Ldr/a$b;", "Ldr/a$d;", "d", "()Ldr/a$d;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeAssignAdmissionContent {

    @NotNull
    private final Assign assign;

    @NotNull
    private final CompletionMessages completionMessages;

    @NotNull
    private final Disclaimer disclaimer;

    @NotNull
    private final ErrorStates errorsStates;

    @NotNull
    private final HawkeyeAssignAdmissionPageCta linkAnotherTicketOrPassCta;

    @NotNull
    private final TextWithAccessibility loadingMessage;

    @NotNull
    private final MAAssetType passIconAsset;

    @NotNull
    private final HawkeyePrimaryCtaContent primaryCtaContent;

    @NotNull
    private final ReAssign reassign;

    @NotNull
    private final TextWithAccessibility removalLoadingMessage;

    @NotNull
    private final HawkeyeAssignAdmissionPageCta removeIconLabelCta;

    @NotNull
    private final TextWithAccessibility secondaryCtaContent;

    @NotNull
    private final MAAssetType specialEventIconAsset;

    @NotNull
    private final MAAssetType ticketIconAsset;

    @NotNull
    private final TextWithAccessibility updateAdmissionButtonText;

    /* JADX INFO: renamed from: dr.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Ldr/a$a;", "Ldr/a$g;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "headerTitle", "headerSubtitle", "loadingMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeaderTitle", "a", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Assign implements g {

        @NotNull
        private final TextWithAccessibility headerSubtitle;

        @NotNull
        private final TextWithAccessibility headerTitle;

        @NotNull
        private final TextWithAccessibility loadingMessage;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public Assign(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "headerTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "headerSubtitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "loadingMessage");
            this.screenTitle = textWithAccessibility;
            this.headerTitle = textWithAccessibility2;
            this.headerSubtitle = textWithAccessibility3;
            this.loadingMessage = textWithAccessibility4;
        }

        @Override // dr.HawkeyeAssignAdmissionContent.g
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public TextWithAccessibility getHeaderSubtitle() {
            return this.headerSubtitle;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getLoadingMessage() {
            return this.loadingMessage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Assign)) {
                return false;
            }
            Assign assign = (Assign) other;
            return Intrinsics.areEqual(this.screenTitle, assign.screenTitle) && Intrinsics.areEqual(this.headerTitle, assign.headerTitle) && Intrinsics.areEqual(this.headerSubtitle, assign.headerSubtitle) && Intrinsics.areEqual(this.loadingMessage, assign.loadingMessage);
        }

        @Override // dr.HawkeyeAssignAdmissionContent.g
        @NotNull
        public TextWithAccessibility getHeaderTitle() {
            return this.headerTitle;
        }

        @Override // dr.HawkeyeAssignAdmissionContent.g
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return (((((this.screenTitle.hashCode() * 31) + this.headerTitle.hashCode()) * 31) + this.headerSubtitle.hashCode()) * 31) + this.loadingMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Assign(screenTitle=" + this.screenTitle + ", headerTitle=" + this.headerTitle + ", headerSubtitle=" + this.headerSubtitle + ", loadingMessage=" + this.loadingMessage + ")";
        }
    }

    /* JADX INFO: renamed from: dr.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Ldr/a$b;", StringUtils.EMPTY, "Lwq/e;", "remove", "assign", "reassign", "<init>", "(Lwq/e;Lwq/e;Lwq/e;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "c", "()Lwq/e;", "a", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CompletionMessages {

        @NotNull
        private final HawkeyeTextWithIcon assign;

        @NotNull
        private final HawkeyeTextWithIcon reassign;

        @NotNull
        private final HawkeyeTextWithIcon remove;

        public CompletionMessages(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon2, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon3) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "remove");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon2, "assign");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon3, "reassign");
            this.remove = hawkeyeTextWithIcon;
            this.assign = hawkeyeTextWithIcon2;
            this.reassign = hawkeyeTextWithIcon3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeTextWithIcon getAssign() {
            return this.assign;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeTextWithIcon getReassign() {
            return this.reassign;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeTextWithIcon getRemove() {
            return this.remove;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletionMessages)) {
                return false;
            }
            CompletionMessages completionMessages = (CompletionMessages) other;
            return Intrinsics.areEqual(this.remove, completionMessages.remove) && Intrinsics.areEqual(this.assign, completionMessages.assign) && Intrinsics.areEqual(this.reassign, completionMessages.reassign);
        }

        public int hashCode() {
            return (((this.remove.hashCode() * 31) + this.assign.hashCode()) * 31) + this.reassign.hashCode();
        }

        @NotNull
        public String toString() {
            return "CompletionMessages(remove=" + this.remove + ", assign=" + this.assign + ", reassign=" + this.reassign + ")";
        }
    }

    /* JADX INFO: renamed from: dr.a$c, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Ldr/a$c;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "paragraphText", "Lyq/a;", "deeplink", "deeplinkText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyq/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "Landroid/text/SpannableString;", "c", "()Landroid/text/SpannableString;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lyq/a;", "a", "()Lyq/a;", "getDeeplinkText", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disclaimer {

        @Nullable
        private final DeepLinkDestination deeplink;

        @Nullable
        private final TextWithAccessibility deeplinkText;

        @NotNull
        private final TextWithAccessibility paragraphText;

        public Disclaimer(@NotNull TextWithAccessibility textWithAccessibility, @Nullable DeepLinkDestination deepLinkDestination, @Nullable TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "paragraphText");
            this.paragraphText = textWithAccessibility;
            this.deeplink = deepLinkDestination;
            this.deeplinkText = textWithAccessibility2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeepLinkDestination getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getParagraphText() {
            return this.paragraphText;
        }

        @NotNull
        public final SpannableString c() {
            if (this.deeplink == null || this.deeplinkText == null || !StringsKt.contains$default(this.paragraphText.getText(), "{LINK}", false, 2, (Object) null)) {
                return new SpannableString(this.paragraphText.getText());
            }
            String strReplace$default = StringsKt.replace$default(this.paragraphText.getText(), "{LINK}", this.deeplinkText.getText(), false, 4, (Object) null);
            SpannableString spannableString = new SpannableString(strReplace$default);
            int iIndexOf$default = StringsKt.indexOf$default(strReplace$default, this.deeplinkText.getText(), 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                return spannableString;
            }
            int length = this.deeplinkText.getText().length() + iIndexOf$default;
            spannableString.setSpan(new LinkWithoutUnderline(this.deeplink.getLink()), iIndexOf$default, length, 0);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0079BC")), iIndexOf$default, length, 0);
            return spannableString;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.areEqual(this.paragraphText, disclaimer.paragraphText) && Intrinsics.areEqual(this.deeplink, disclaimer.deeplink) && Intrinsics.areEqual(this.deeplinkText, disclaimer.deeplinkText);
        }

        public int hashCode() {
            int iHashCode = this.paragraphText.hashCode() * 31;
            DeepLinkDestination deepLinkDestination = this.deeplink;
            int iHashCode2 = (iHashCode + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility = this.deeplinkText;
            return iHashCode2 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Disclaimer(paragraphText=" + this.paragraphText + ", deeplink=" + this.deeplink + ", deeplinkText=" + this.deeplinkText + ")";
        }
    }

    /* JADX INFO: renamed from: dr.a$d, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ldr/a$d;", StringUtils.EMPTY, "Lwq/c;", "removeError", "assignError", "Lwq/d;", "getAdmissionsError", "<init>", "(Lwq/c;Lwq/c;Lwq/d;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/c;", "c", "()Lwq/c;", "a", "Lwq/d;", "b", "()Lwq/d;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorStates {

        @NotNull
        private final HawkeyeErrorBannerScreenContent assignError;

        @NotNull
        private final HawkeyeFullScreenErrorState getAdmissionsError;

        @NotNull
        private final HawkeyeErrorBannerScreenContent removeError;

        public ErrorStates(@NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent2, @NotNull HawkeyeFullScreenErrorState hawkeyeFullScreenErrorState) {
            Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent, "removeError");
            Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent2, "assignError");
            Intrinsics.checkNotNullParameter(hawkeyeFullScreenErrorState, "getAdmissionsError");
            this.removeError = hawkeyeErrorBannerScreenContent;
            this.assignError = hawkeyeErrorBannerScreenContent2;
            this.getAdmissionsError = hawkeyeFullScreenErrorState;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeErrorBannerScreenContent getAssignError() {
            return this.assignError;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeFullScreenErrorState getGetAdmissionsError() {
            return this.getAdmissionsError;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeErrorBannerScreenContent getRemoveError() {
            return this.removeError;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorStates)) {
                return false;
            }
            ErrorStates errorStates = (ErrorStates) other;
            return Intrinsics.areEqual(this.removeError, errorStates.removeError) && Intrinsics.areEqual(this.assignError, errorStates.assignError) && Intrinsics.areEqual(this.getAdmissionsError, errorStates.getAdmissionsError);
        }

        public int hashCode() {
            return (((this.removeError.hashCode() * 31) + this.assignError.hashCode()) * 31) + this.getAdmissionsError.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorStates(removeError=" + this.removeError + ", assignError=" + this.assignError + ", getAdmissionsError=" + this.getAdmissionsError + ")";
        }
    }

    /* JADX INFO: renamed from: dr.a$e, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ldr/a$e;", StringUtils.EMPTY, "Lwq/e;", "textWithIcon", "Lyq/a;", "deeplink", "<init>", "(Lwq/e;Lyq/a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "b", "()Lwq/e;", "Lyq/a;", "a", "()Lyq/a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeAssignAdmissionPageCta {

        @Nullable
        private final DeepLinkDestination deeplink;

        @NotNull
        private final HawkeyeTextWithIcon textWithIcon;

        public HawkeyeAssignAdmissionPageCta(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @Nullable DeepLinkDestination deepLinkDestination) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "textWithIcon");
            this.textWithIcon = hawkeyeTextWithIcon;
            this.deeplink = deepLinkDestination;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeepLinkDestination getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeTextWithIcon getTextWithIcon() {
            return this.textWithIcon;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeAssignAdmissionPageCta)) {
                return false;
            }
            HawkeyeAssignAdmissionPageCta hawkeyeAssignAdmissionPageCta = (HawkeyeAssignAdmissionPageCta) other;
            return Intrinsics.areEqual(this.textWithIcon, hawkeyeAssignAdmissionPageCta.textWithIcon) && Intrinsics.areEqual(this.deeplink, hawkeyeAssignAdmissionPageCta.deeplink);
        }

        public int hashCode() {
            int iHashCode = this.textWithIcon.hashCode() * 31;
            DeepLinkDestination deepLinkDestination = this.deeplink;
            return iHashCode + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode());
        }

        @NotNull
        public String toString() {
            return "HawkeyeAssignAdmissionPageCta(textWithIcon=" + this.textWithIcon + ", deeplink=" + this.deeplink + ")";
        }
    }

    /* JADX INFO: renamed from: dr.a$f, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Ldr/a$f;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "assign", "reassign", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyePrimaryCtaContent {

        @NotNull
        private final TextWithAccessibility assign;

        @NotNull
        private final TextWithAccessibility reassign;

        public HawkeyePrimaryCtaContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "assign");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "reassign");
            this.assign = textWithAccessibility;
            this.reassign = textWithAccessibility2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getAssign() {
            return this.assign;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getReassign() {
            return this.reassign;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyePrimaryCtaContent)) {
                return false;
            }
            HawkeyePrimaryCtaContent hawkeyePrimaryCtaContent = (HawkeyePrimaryCtaContent) other;
            return Intrinsics.areEqual(this.assign, hawkeyePrimaryCtaContent.assign) && Intrinsics.areEqual(this.reassign, hawkeyePrimaryCtaContent.reassign);
        }

        public int hashCode() {
            return (this.assign.hashCode() * 31) + this.reassign.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyePrimaryCtaContent(assign=" + this.assign + ", reassign=" + this.reassign + ")";
        }
    }

    /* JADX INFO: renamed from: dr.a$g */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\u0082\u0001\u0002\n\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Ldr/a$g;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "getHeaderTitle", "headerTitle", "a", "headerSubtitle", "Ldr/a$a;", "Ldr/a$h;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface g {
        @NotNull
        /* JADX INFO: renamed from: a */
        TextWithAccessibility getHeaderSubtitle();

        @NotNull
        TextWithAccessibility getHeaderTitle();

        @NotNull
        TextWithAccessibility getScreenTitle();
    }

    /* JADX INFO: renamed from: dr.a$h, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Ldr/a$h;", "Ldr/a$g;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "headerTitle", "headerSubtitle", "loadingMessage", "currentHeaderTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeaderTitle", "a", "c", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReAssign implements g {

        @NotNull
        private final TextWithAccessibility currentHeaderTitle;

        @NotNull
        private final TextWithAccessibility headerSubtitle;

        @NotNull
        private final TextWithAccessibility headerTitle;

        @NotNull
        private final TextWithAccessibility loadingMessage;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public ReAssign(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "headerTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "headerSubtitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "loadingMessage");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "currentHeaderTitle");
            this.screenTitle = textWithAccessibility;
            this.headerTitle = textWithAccessibility2;
            this.headerSubtitle = textWithAccessibility3;
            this.loadingMessage = textWithAccessibility4;
            this.currentHeaderTitle = textWithAccessibility5;
        }

        @Override // dr.HawkeyeAssignAdmissionContent.g
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public TextWithAccessibility getHeaderSubtitle() {
            return this.headerSubtitle;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getCurrentHeaderTitle() {
            return this.currentHeaderTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public TextWithAccessibility getLoadingMessage() {
            return this.loadingMessage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReAssign)) {
                return false;
            }
            ReAssign reAssign = (ReAssign) other;
            return Intrinsics.areEqual(this.screenTitle, reAssign.screenTitle) && Intrinsics.areEqual(this.headerTitle, reAssign.headerTitle) && Intrinsics.areEqual(this.headerSubtitle, reAssign.headerSubtitle) && Intrinsics.areEqual(this.loadingMessage, reAssign.loadingMessage) && Intrinsics.areEqual(this.currentHeaderTitle, reAssign.currentHeaderTitle);
        }

        @Override // dr.HawkeyeAssignAdmissionContent.g
        @NotNull
        public TextWithAccessibility getHeaderTitle() {
            return this.headerTitle;
        }

        @Override // dr.HawkeyeAssignAdmissionContent.g
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return (((((((this.screenTitle.hashCode() * 31) + this.headerTitle.hashCode()) * 31) + this.headerSubtitle.hashCode()) * 31) + this.loadingMessage.hashCode()) * 31) + this.currentHeaderTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReAssign(screenTitle=" + this.screenTitle + ", headerTitle=" + this.headerTitle + ", headerSubtitle=" + this.headerSubtitle + ", loadingMessage=" + this.loadingMessage + ", currentHeaderTitle=" + this.currentHeaderTitle + ")";
        }
    }

    public HawkeyeAssignAdmissionContent(@NotNull Assign assign, @NotNull ReAssign reAssign, @NotNull HawkeyeAssignAdmissionPageCta hawkeyeAssignAdmissionPageCta, @NotNull HawkeyeAssignAdmissionPageCta hawkeyeAssignAdmissionPageCta2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull HawkeyePrimaryCtaContent hawkeyePrimaryCtaContent, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2, @NotNull MAAssetType mAAssetType3, @NotNull Disclaimer disclaimer, @NotNull CompletionMessages completionMessages, @NotNull ErrorStates errorStates) {
        Intrinsics.checkNotNullParameter(assign, "assign");
        Intrinsics.checkNotNullParameter(reAssign, "reassign");
        Intrinsics.checkNotNullParameter(hawkeyeAssignAdmissionPageCta, "linkAnotherTicketOrPassCta");
        Intrinsics.checkNotNullParameter(hawkeyeAssignAdmissionPageCta2, "removeIconLabelCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "updateAdmissionButtonText");
        Intrinsics.checkNotNullParameter(hawkeyePrimaryCtaContent, "primaryCtaContent");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "secondaryCtaContent");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "loadingMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "removalLoadingMessage");
        Intrinsics.checkNotNullParameter(mAAssetType, "ticketIconAsset");
        Intrinsics.checkNotNullParameter(mAAssetType2, "passIconAsset");
        Intrinsics.checkNotNullParameter(mAAssetType3, "specialEventIconAsset");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(completionMessages, "completionMessages");
        Intrinsics.checkNotNullParameter(errorStates, "errorsStates");
        this.assign = assign;
        this.reassign = reAssign;
        this.linkAnotherTicketOrPassCta = hawkeyeAssignAdmissionPageCta;
        this.removeIconLabelCta = hawkeyeAssignAdmissionPageCta2;
        this.updateAdmissionButtonText = textWithAccessibility;
        this.primaryCtaContent = hawkeyePrimaryCtaContent;
        this.secondaryCtaContent = textWithAccessibility2;
        this.loadingMessage = textWithAccessibility3;
        this.removalLoadingMessage = textWithAccessibility4;
        this.ticketIconAsset = mAAssetType;
        this.passIconAsset = mAAssetType2;
        this.specialEventIconAsset = mAAssetType3;
        this.disclaimer = disclaimer;
        this.completionMessages = completionMessages;
        this.errorsStates = errorStates;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Assign getAssign() {
        return this.assign;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CompletionMessages getCompletionMessages() {
        return this.completionMessages;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ErrorStates getErrorsStates() {
        return this.errorsStates;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeAssignAdmissionPageCta getLinkAnotherTicketOrPassCta() {
        return this.linkAnotherTicketOrPassCta;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeAssignAdmissionContent)) {
            return false;
        }
        HawkeyeAssignAdmissionContent hawkeyeAssignAdmissionContent = (HawkeyeAssignAdmissionContent) other;
        return Intrinsics.areEqual(this.assign, hawkeyeAssignAdmissionContent.assign) && Intrinsics.areEqual(this.reassign, hawkeyeAssignAdmissionContent.reassign) && Intrinsics.areEqual(this.linkAnotherTicketOrPassCta, hawkeyeAssignAdmissionContent.linkAnotherTicketOrPassCta) && Intrinsics.areEqual(this.removeIconLabelCta, hawkeyeAssignAdmissionContent.removeIconLabelCta) && Intrinsics.areEqual(this.updateAdmissionButtonText, hawkeyeAssignAdmissionContent.updateAdmissionButtonText) && Intrinsics.areEqual(this.primaryCtaContent, hawkeyeAssignAdmissionContent.primaryCtaContent) && Intrinsics.areEqual(this.secondaryCtaContent, hawkeyeAssignAdmissionContent.secondaryCtaContent) && Intrinsics.areEqual(this.loadingMessage, hawkeyeAssignAdmissionContent.loadingMessage) && Intrinsics.areEqual(this.removalLoadingMessage, hawkeyeAssignAdmissionContent.removalLoadingMessage) && Intrinsics.areEqual(this.ticketIconAsset, hawkeyeAssignAdmissionContent.ticketIconAsset) && Intrinsics.areEqual(this.passIconAsset, hawkeyeAssignAdmissionContent.passIconAsset) && Intrinsics.areEqual(this.specialEventIconAsset, hawkeyeAssignAdmissionContent.specialEventIconAsset) && Intrinsics.areEqual(this.disclaimer, hawkeyeAssignAdmissionContent.disclaimer) && Intrinsics.areEqual(this.completionMessages, hawkeyeAssignAdmissionContent.completionMessages) && Intrinsics.areEqual(this.errorsStates, hawkeyeAssignAdmissionContent.errorsStates);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextWithAccessibility getLoadingMessage() {
        return this.loadingMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final MAAssetType getPassIconAsset() {
        return this.passIconAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HawkeyePrimaryCtaContent getPrimaryCtaContent() {
        return this.primaryCtaContent;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.assign.hashCode() * 31) + this.reassign.hashCode()) * 31) + this.linkAnotherTicketOrPassCta.hashCode()) * 31) + this.removeIconLabelCta.hashCode()) * 31) + this.updateAdmissionButtonText.hashCode()) * 31) + this.primaryCtaContent.hashCode()) * 31) + this.secondaryCtaContent.hashCode()) * 31) + this.loadingMessage.hashCode()) * 31) + this.removalLoadingMessage.hashCode()) * 31) + this.ticketIconAsset.hashCode()) * 31) + this.passIconAsset.hashCode()) * 31) + this.specialEventIconAsset.hashCode()) * 31) + this.disclaimer.hashCode()) * 31) + this.completionMessages.hashCode()) * 31) + this.errorsStates.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final ReAssign getReassign() {
        return this.reassign;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextWithAccessibility getRemovalLoadingMessage() {
        return this.removalLoadingMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final HawkeyeAssignAdmissionPageCta getRemoveIconLabelCta() {
        return this.removeIconLabelCta;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextWithAccessibility getSecondaryCtaContent() {
        return this.secondaryCtaContent;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final MAAssetType getSpecialEventIconAsset() {
        return this.specialEventIconAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final MAAssetType getTicketIconAsset() {
        return this.ticketIconAsset;
    }

    @NotNull
    public String toString() {
        return "HawkeyeAssignAdmissionContent(assign=" + this.assign + ", reassign=" + this.reassign + ", linkAnotherTicketOrPassCta=" + this.linkAnotherTicketOrPassCta + ", removeIconLabelCta=" + this.removeIconLabelCta + ", updateAdmissionButtonText=" + this.updateAdmissionButtonText + ", primaryCtaContent=" + this.primaryCtaContent + ", secondaryCtaContent=" + this.secondaryCtaContent + ", loadingMessage=" + this.loadingMessage + ", removalLoadingMessage=" + this.removalLoadingMessage + ", ticketIconAsset=" + this.ticketIconAsset + ", passIconAsset=" + this.passIconAsset + ", specialEventIconAsset=" + this.specialEventIconAsset + ", disclaimer=" + this.disclaimer + ", completionMessages=" + this.completionMessages + ", errorsStates=" + this.errorsStates + ")";
    }
}
