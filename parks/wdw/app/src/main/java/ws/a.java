package ws;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lws/a;", "", "Lws/a$a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: ws.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lws/a$a;", "", "<init>", "()V", "b", "a", "Lws/a$a$a;", "Lws/a$a$b;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0118a {

        /* JADX INFO: renamed from: ws.a$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lws/a$a$a;", "Lws/a$a;", "Lcom/disney/wdpro/hawkeye/headless/nfc/b$b;", "nfcErrorState", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/nfc/b$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/nfc/b$b;", "a", "()Lcom/disney/wdpro/hawkeye/headless/nfc/b$b;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends AbstractC0118a {

            @NotNull
            private final com.disney.wdpro.hawkeye.headless.nfc.b.AbstractC0075b nfcErrorState;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull com.disney.wdpro.hawkeye.headless.nfc.b.AbstractC0075b abstractC0075b) {
                super(null);
                Intrinsics.checkNotNullParameter(abstractC0075b, "nfcErrorState");
                this.nfcErrorState = abstractC0075b;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final com.disney.wdpro.hawkeye.headless.nfc.b.AbstractC0075b getNfcErrorState() {
                return this.nfcErrorState;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.nfcErrorState, ((Failure) other).nfcErrorState);
            }

            public int hashCode() {
                return this.nfcErrorState.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(nfcErrorState=" + this.nfcErrorState + ")";
            }
        }

        /* JADX INFO: renamed from: ws.a$a$b, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lws/a$a$b;", "Lws/a$a;", "Lpo0/i;", "Lfu/a;", "nfcScanFlow", "<init>", "(Lpo0/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lpo0/i;", "a", "()Lpo0/i;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success extends AbstractC0118a {

            @NotNull
            private final i<fu.a> nfcScanFlow;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Success(@NotNull i<? extends fu.a> iVar) {
                super(null);
                Intrinsics.checkNotNullParameter(iVar, "nfcScanFlow");
                this.nfcScanFlow = iVar;
            }

            @NotNull
            public final i<fu.a> a() {
                return this.nfcScanFlow;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.nfcScanFlow, ((Success) other).nfcScanFlow);
            }

            public int hashCode() {
                return this.nfcScanFlow.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(nfcScanFlow=" + this.nfcScanFlow + ")";
            }
        }

        public /* synthetic */ AbstractC0118a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0118a() {
        }
    }

    @Nullable
    Object a(@NotNull Continuation<? super AbstractC0118a> continuation);
}
