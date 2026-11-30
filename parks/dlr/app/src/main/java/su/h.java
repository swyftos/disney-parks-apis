package su;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u00020\u00012\u00020\u0002:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lsu/h;", "Los/b;", "", "Lru/b;", "reporter", "<init>", "(Lru/b;)V", "Lru/b;", "", "moduleName", "Ljava/lang/String;", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements os.b {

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
    private final ru.b reporter;
    public static final int $stable = 8;

    @Inject
    public h(@NotNull ru.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "reporter");
        this.reporter = bVar;
        this.moduleName = ru.a.TOKENS.getValue();
    }
}
