package p335z8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: compiled from: NicknameChangeScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lz8/L;", "Lv8/a;", "<init>", "()V", "a", "b", "c", "Lz8/L$a;", "Lz8/L$b;", "Lz8/L$c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class L implements a {

    /* JADX INFO: renamed from: z8.L$a, reason: from toString */
    /* JADX INFO: compiled from: NicknameChangeScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/L$a;", "Lz8/L;", "", "isSucceededTicketNameChange", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NicknameChanged extends L {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isSucceededTicketNameChange;

        public NicknameChanged(boolean z10) {
            super(null);
            this.isSucceededTicketNameChange = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsSucceededTicketNameChange() {
            return this.isSucceededTicketNameChange;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NicknameChanged) && this.isSucceededTicketNameChange == ((NicknameChanged) other).isSucceededTicketNameChange;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSucceededTicketNameChange);
        }

        public String toString() {
            return "NicknameChanged(isSucceededTicketNameChange=" + this.isSucceededTicketNameChange + ")";
        }
    }

    /* JADX INFO: renamed from: z8.L$b, reason: from toString */
    /* JADX INFO: compiled from: NicknameChangeScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/L$b;", "Lz8/L;", "", "initNickname", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NicknameInit extends L {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String initNickname;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NicknameInit(String initNickname) {
            super(null);
            C4448t.f(initNickname, "initNickname");
            this.initNickname = initNickname;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getInitNickname() {
            return this.initNickname;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NicknameInit) && C4448t.a(this.initNickname, ((NicknameInit) other).initNickname);
        }

        public int hashCode() {
            return this.initNickname.hashCode();
        }

        public String toString() {
            return "NicknameInit(initNickname=" + this.initNickname + ")";
        }
    }

    /* JADX INFO: renamed from: z8.L$c, reason: from toString */
    /* JADX INFO: compiled from: NicknameChangeScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/L$c;", "Lz8/L;", "", "updateNickname", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NicknameUpdated extends L {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String updateNickname;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NicknameUpdated(String updateNickname) {
            super(null);
            C4448t.f(updateNickname, "updateNickname");
            this.updateNickname = updateNickname;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getUpdateNickname() {
            return this.updateNickname;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NicknameUpdated) && C4448t.a(this.updateNickname, ((NicknameUpdated) other).updateNickname);
        }

        public int hashCode() {
            return this.updateNickname.hashCode();
        }

        public String toString() {
            return "NicknameUpdated(updateNickname=" + this.updateNickname + ")";
        }
    }

    public /* synthetic */ L(C4440k c4440k) {
        this();
    }

    private L() {
    }
}
