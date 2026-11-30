package tl0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ul0.CarouselBranding;
import ul0.ChatFeedBranding;
import ul0.CommonBranding;
import ul0.FallbackBranding;
import ul0.FormBranding;
import ul0.LoadingBranding;
import ul0.OptionsBranding;
import ul0.PreChatBranding;
import ul0.TranscriptBranding;

/* JADX INFO: renamed from: tl0.c, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001#BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b'\u00103R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b1\u00108R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b/\u00109\u001a\u0004\b#\u0010:R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010=¨\u0006?"}, d2 = {"Ltl0/c;", "", "Lul0/c;", "common", "Lul0/f;", "loading", "Lul0/d;", "fallback", "Lul0/i;", "preChat", "Lul0/b;", "chatFeed", "Lul0/h;", "options", "Lul0/e;", "form", "Lul0/a;", "carousel", "Lul0/j;", "transcript", "<init>", "(Lul0/c;Lul0/f;Lul0/d;Lul0/i;Lul0/b;Lul0/h;Lul0/e;Lul0/a;Lul0/j;)V", "Ltl0/f;", "colorTokens", "(Ltl0/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lul0/c;", "c", "()Lul0/c;", "b", "Lul0/f;", "f", "()Lul0/f;", "Lul0/d;", "d", "()Lul0/d;", "Lul0/i;", "h", "()Lul0/i;", "e", "Lul0/b;", "()Lul0/b;", "Lul0/h;", "g", "()Lul0/h;", "Lul0/e;", "()Lul0/e;", "Lul0/a;", "()Lul0/a;", "i", "Lul0/j;", "()Lul0/j;", "j", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SMIBrandingTokens {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final CommonBranding common;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final LoadingBranding loading;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final FallbackBranding fallback;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final PreChatBranding preChat;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final ChatFeedBranding chatFeed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final OptionsBranding options;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final FormBranding form;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private final CarouselBranding carousel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    private final TranscriptBranding transcript;

    /* JADX INFO: renamed from: tl0.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ltl0/c$a;", "", "<init>", "()V", "Ltl0/c;", "a", "(Ln1/m;I)Ltl0/c;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SMIBrandingTokens a(@Nullable m mVar, int i) {
            if (w.P()) {
                w.Y(-303647180, i, -1, "com.salesforce.android.smi.ui.internal.theme.colors.SMIBrandingTokens.Companion.defaultBrandingTokens (SMIBrandingTokens.kt:51)");
            }
            SMIBrandingTokens sMIBrandingTokens = new SMIBrandingTokens(CommonBranding.INSTANCE.a(mVar, 6), LoadingBranding.INSTANCE.a(mVar, 6), FallbackBranding.INSTANCE.a(mVar, 6), PreChatBranding.INSTANCE.a(mVar, 6), ChatFeedBranding.INSTANCE.a(mVar, 6), OptionsBranding.INSTANCE.a(mVar, 6), FormBranding.INSTANCE.a(mVar, 6), CarouselBranding.INSTANCE.a(mVar, 6), TranscriptBranding.INSTANCE.a(mVar, 6));
            if (w.P()) {
                w.X();
            }
            return sMIBrandingTokens;
        }

        private Companion() {
        }
    }

    public SMIBrandingTokens(@NotNull CommonBranding commonBranding, @NotNull LoadingBranding loadingBranding, @NotNull FallbackBranding fallbackBranding, @NotNull PreChatBranding preChatBranding, @NotNull ChatFeedBranding chatFeedBranding, @NotNull OptionsBranding hVar, @NotNull FormBranding formBranding, @NotNull CarouselBranding carouselBranding, @NotNull TranscriptBranding transcriptBranding) {
        Intrinsics.checkNotNullParameter(commonBranding, "common");
        Intrinsics.checkNotNullParameter(loadingBranding, "loading");
        Intrinsics.checkNotNullParameter(fallbackBranding, "fallback");
        Intrinsics.checkNotNullParameter(preChatBranding, "preChat");
        Intrinsics.checkNotNullParameter(chatFeedBranding, "chatFeed");
        Intrinsics.checkNotNullParameter(hVar, "options");
        Intrinsics.checkNotNullParameter(formBranding, "form");
        Intrinsics.checkNotNullParameter(carouselBranding, "carousel");
        Intrinsics.checkNotNullParameter(transcriptBranding, "transcript");
        this.common = commonBranding;
        this.loading = loadingBranding;
        this.fallback = fallbackBranding;
        this.preChat = preChatBranding;
        this.chatFeed = chatFeedBranding;
        this.options = hVar;
        this.form = formBranding;
        this.carousel = carouselBranding;
        this.transcript = transcriptBranding;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CarouselBranding getCarousel() {
        return this.carousel;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ChatFeedBranding getChatFeed() {
        return this.chatFeed;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final CommonBranding getCommon() {
        return this.common;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final FallbackBranding getFallback() {
        return this.fallback;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final FormBranding getForm() {
        return this.form;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMIBrandingTokens)) {
            return false;
        }
        SMIBrandingTokens sMIBrandingTokens = (SMIBrandingTokens) other;
        return Intrinsics.areEqual(this.common, sMIBrandingTokens.common) && Intrinsics.areEqual(this.loading, sMIBrandingTokens.loading) && Intrinsics.areEqual(this.fallback, sMIBrandingTokens.fallback) && Intrinsics.areEqual(this.preChat, sMIBrandingTokens.preChat) && Intrinsics.areEqual(this.chatFeed, sMIBrandingTokens.chatFeed) && Intrinsics.areEqual(this.options, sMIBrandingTokens.options) && Intrinsics.areEqual(this.form, sMIBrandingTokens.form) && Intrinsics.areEqual(this.carousel, sMIBrandingTokens.carousel) && Intrinsics.areEqual(this.transcript, sMIBrandingTokens.transcript);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final LoadingBranding getLoading() {
        return this.loading;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final OptionsBranding getOptions() {
        return this.options;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final PreChatBranding getPreChat() {
        return this.preChat;
    }

    public int hashCode() {
        return (((((((((((((((this.common.hashCode() * 31) + this.loading.hashCode()) * 31) + this.fallback.hashCode()) * 31) + this.preChat.hashCode()) * 31) + this.chatFeed.hashCode()) * 31) + this.options.hashCode()) * 31) + this.form.hashCode()) * 31) + this.carousel.hashCode()) * 31) + this.transcript.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final TranscriptBranding getTranscript() {
        return this.transcript;
    }

    @NotNull
    public String toString() {
        return "SMIBrandingTokens(common=" + this.common + ", loading=" + this.loading + ", fallback=" + this.fallback + ", preChat=" + this.preChat + ", chatFeed=" + this.chatFeed + ", options=" + this.options + ", form=" + this.form + ", carousel=" + this.carousel + ", transcript=" + this.transcript + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SMIBrandingTokens(@NotNull SMIColorTokens sMIColorTokens) {
        this(new CommonBranding(sMIColorTokens), new LoadingBranding(sMIColorTokens), new FallbackBranding(sMIColorTokens), new PreChatBranding(sMIColorTokens), new ChatFeedBranding(sMIColorTokens), new OptionsBranding(sMIColorTokens), new FormBranding(sMIColorTokens), new CarouselBranding(sMIColorTokens), new TranscriptBranding(sMIColorTokens));
        Intrinsics.checkNotNullParameter(sMIColorTokens, "colorTokens");
    }
}
