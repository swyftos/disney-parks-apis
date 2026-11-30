package zr;

import com.disney.wdpro.payments.models.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n30.c;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lzr/b;", "", "<init>", "()V", "d", "b", "a", "c", "e", "Lzr/b$a;", "Lzr/b$b;", "Lzr/b$c;", "Lzr/b$d;", "Lzr/b$e;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {

    /* JADX INFO: renamed from: zr.b$a, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017¨\u0006\u001f"}, d2 = {"Lzr/b$a;", "Lzr/b;", "", "processed", "Lcom/disney/wdpro/payments/models/m;", "cards", "", "error", "canRetry", "<init>", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getProcessed", "()Z", "Lcom/disney/wdpro/payments/models/m;", "getCards", "()Lcom/disney/wdpro/payments/models/m;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "getCanRetry", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnCardsProcessed extends b {
        private final boolean canRetry;
        private final m cards;
        private final Throwable error;
        private final boolean processed;

        public OnCardsProcessed(boolean z, m mVar, Throwable th, boolean z2) {
            super(null);
            this.processed = z;
            this.cards = mVar;
            this.error = th;
            this.canRetry = z2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCardsProcessed)) {
                return false;
            }
            OnCardsProcessed onCardsProcessed = (OnCardsProcessed) other;
            return this.processed == onCardsProcessed.processed && Intrinsics.areEqual(this.cards, onCardsProcessed.cards) && Intrinsics.areEqual(this.error, onCardsProcessed.error) && this.canRetry == onCardsProcessed.canRetry;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.processed) * 31;
            m mVar = this.cards;
            int iHashCode2 = (iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31;
            Throwable th = this.error;
            return ((iHashCode2 + (th != null ? th.hashCode() : 0)) * 31) + Boolean.hashCode(this.canRetry);
        }

        public String toString() {
            return "OnCardsProcessed(processed=" + this.processed + ", cards=" + this.cards + ", error=" + this.error + ", canRetry=" + this.canRetry + ")";
        }
    }

    /* JADX INFO: renamed from: zr.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lzr/b$b;", "Lzr/b;", "", "title", "subtitle", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnError extends b {
        private final Throwable error;
        private final String subtitle;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnError(String str, String str2, Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "subtitle");
            this.title = str;
            this.subtitle = str2;
            this.error = th;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnError)) {
                return false;
            }
            OnError onError = (OnError) other;
            return Intrinsics.areEqual(this.title, onError.title) && Intrinsics.areEqual(this.subtitle, onError.subtitle) && Intrinsics.areEqual(this.error, onError.error);
        }

        public int hashCode() {
            int iHashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
            Throwable th = this.error;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            return "OnError(title=" + this.title + ", subtitle=" + this.subtitle + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: zr.b$c, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lzr/b$c;", "Lzr/b;", "", "ready", "", "Lr30/a;", "cards", "<init>", "(ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getReady", "()Z", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnReadyToProcess extends b {
        private final List<r30.a> cards;
        private final boolean ready;

        public OnReadyToProcess(boolean z, List<r30.a> list) {
            super(null);
            this.ready = z;
            this.cards = list;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnReadyToProcess)) {
                return false;
            }
            OnReadyToProcess onReadyToProcess = (OnReadyToProcess) other;
            return this.ready == onReadyToProcess.ready && Intrinsics.areEqual(this.cards, onReadyToProcess.cards);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.ready) * 31;
            List<r30.a> list = this.cards;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "OnReadyToProcess(ready=" + this.ready + ", cards=" + this.cards + ")";
        }
    }

    /* JADX INFO: renamed from: zr.b$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lzr/b$d;", "Lzr/b;", "", "loaded", "", "error", "<init>", "(ZLjava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getLoaded", "()Z", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnSessionLoaded extends b {
        private final Throwable error;
        private final boolean loaded;

        public OnSessionLoaded(boolean z, Throwable th) {
            super(null);
            this.loaded = z;
            this.error = th;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnSessionLoaded)) {
                return false;
            }
            OnSessionLoaded onSessionLoaded = (OnSessionLoaded) other;
            return this.loaded == onSessionLoaded.loaded && Intrinsics.areEqual(this.error, onSessionLoaded.error);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.loaded) * 31;
            Throwable th = this.error;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            return "OnSessionLoaded(loaded=" + this.loaded + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: zr.b$e, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lzr/b$e;", "Lzr/b;", "Ln30/c;", "event", "<init>", "(Ln30/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ln30/c;", "getEvent", "()Ln30/c;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnUserEvent extends b {
        private final c event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnUserEvent(c cVar) {
            super(null);
            Intrinsics.checkNotNullParameter(cVar, "event");
            this.event = cVar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnUserEvent) && this.event == ((OnUserEvent) other).event;
        }

        public int hashCode() {
            return this.event.hashCode();
        }

        public String toString() {
            return "OnUserEvent(event=" + this.event + ")";
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}
