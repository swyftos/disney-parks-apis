package fv;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lfv/h;", "Lbt/b;", "Lbt/e;", "Lev/b;", "reporter", "<init>", "(Lev/b;)V", "", "bandQuantityNeedingTokens", "", "e", "(I)V", "", "reason", "b", "(ILjava/lang/String;)V", "c", "vid", "a", "(Ljava/lang/String;)V", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "f", "Lev/b;", "moduleName", "Ljava/lang/String;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements bt.b, bt.e {

    @NotNull
    private static final String ERROR_DESCRIPTION_PLACEHOLDER = "{errorDescription}";

    @NotNull
    private static final String FETCH_BLE_TOKENS_BEGIN_MESSAGE = "Attempt to fetch tokens";

    @NotNull
    private static final String FETCH_BLE_TOKENS_EVENT_TYPE = "Fetch BLE Tokens";

    @NotNull
    private static final String FETCH_BLE_TOKENS_FAIL_MESSAGE_TEMPLATE = "Failed to download tokens due to error: {errorDescription} ";

    @NotNull
    private static final String FETCH_BLE_TOKENS_SUCCESS_MESSAGE = "Attempt to fetch tokens";

    @NotNull
    private static final String SEND_TOKEN_BEGIN_MESSAGE = "Attempting to send token to band";

    @NotNull
    private static final String SEND_TOKEN_EVENT_TYPE = "Send Token";

    @NotNull
    private static final String SEND_TOKEN_FAIL_MESSAGE_TEMPLATE = "Failed to send tokens to band due to error: {errorDescription}";

    @NotNull
    private static final String SEND_TOKEN_SUCCESS_MESSAGE = "Tokens sent successfully";

    @NotNull
    private final String moduleName;

    @NotNull
    private final ev.b reporter;
    public static final int $stable = 8;

    @Inject
    public h(@NotNull ev.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "reporter");
        this.reporter = bVar;
        this.moduleName = ev.a.TOKENS.getValue();
    }

    public void a(@NotNull String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.reporter.reportCustomEvent(this.moduleName, SEND_TOKEN_EVENT_TYPE, SEND_TOKEN_BEGIN_MESSAGE, MapsKt.mapOf(TuplesKt.to("VID", vid)));
    }

    public void b(int bandQuantityNeedingTokens, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reporter.reportCustomEvent(this.moduleName, FETCH_BLE_TOKENS_EVENT_TYPE, StringsKt.replace$default(FETCH_BLE_TOKENS_FAIL_MESSAGE_TEMPLATE, ERROR_DESCRIPTION_PLACEHOLDER, reason, false, 4, (Object) null), MapsKt.mapOf(TuplesKt.to("BandQuantityNeedingTokens", String.valueOf(bandQuantityNeedingTokens))));
    }

    public void c(int bandQuantityNeedingTokens) {
        this.reporter.reportCustomEvent(this.moduleName, FETCH_BLE_TOKENS_EVENT_TYPE, "Attempt to fetch tokens", MapsKt.mapOf(TuplesKt.to("BandQuantityNeedingTokens", String.valueOf(bandQuantityNeedingTokens))));
    }

    public void d(@NotNull String vid, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reporter.reportCustomEvent(this.moduleName, SEND_TOKEN_EVENT_TYPE, StringsKt.replace$default(SEND_TOKEN_FAIL_MESSAGE_TEMPLATE, ERROR_DESCRIPTION_PLACEHOLDER, reason, false, 4, (Object) null), MapsKt.mapOf(TuplesKt.to("VID", vid)));
    }

    public void e(int bandQuantityNeedingTokens) {
        this.reporter.reportCustomEvent(this.moduleName, FETCH_BLE_TOKENS_EVENT_TYPE, "Attempt to fetch tokens", MapsKt.mapOf(TuplesKt.to("BandQuantityNeedingTokens", String.valueOf(bandQuantityNeedingTokens))));
    }

    public void f(@NotNull String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.reporter.reportCustomEvent(this.moduleName, SEND_TOKEN_EVENT_TYPE, SEND_TOKEN_SUCCESS_MESSAGE, MapsKt.mapOf(TuplesKt.to("VID", vid)));
    }
}
