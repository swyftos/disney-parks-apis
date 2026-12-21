package p335z8;

import D7.GetTicketInfoResponseV7;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p220qa.I;
import p283v8.a;

/* JADX INFO: compiled from: TicketDetailScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lz8/d0;", "Lv8/a;", "<init>", "()V", "e", "g", "c", "a", "d", "b", "f", "Lz8/d0$a;", "Lz8/d0$b;", "Lz8/d0$c;", "Lz8/d0$d;", "Lz8/d0$e;", "Lz8/d0$f;", "Lz8/d0$g;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d0 implements a {

    /* JADX INFO: renamed from: z8.d0$a, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lz8/d0$a;", "Lz8/d0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "isNeededActivityClose", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ActivityCloseNeeded extends d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isNeededActivityClose;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsNeededActivityClose() {
            return this.isNeededActivityClose;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActivityCloseNeeded) && this.isNeededActivityClose == ((ActivityCloseNeeded) other).isNeededActivityClose;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isNeededActivityClose);
        }

        public String toString() {
            return "ActivityCloseNeeded(isNeededActivityClose=" + this.isNeededActivityClose + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d0$b, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/d0$b;", "Lz8/d0;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "fastPassEntitlement", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FastPassEntitlementResponseRequested extends d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final FastPassEntitlementResponseV6 fastPassEntitlement;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FastPassEntitlementResponseRequested(FastPassEntitlementResponseV6 fastPassEntitlement) {
            super(null);
            C4448t.f(fastPassEntitlement, "fastPassEntitlement");
            this.fastPassEntitlement = fastPassEntitlement;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FastPassEntitlementResponseV6 getFastPassEntitlement() {
            return this.fastPassEntitlement;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FastPassEntitlementResponseRequested) && C4448t.a(this.fastPassEntitlement, ((FastPassEntitlementResponseRequested) other).fastPassEntitlement);
        }

        public int hashCode() {
            return this.fastPassEntitlement.hashCode();
        }

        public String toString() {
            return "FastPassEntitlementResponseRequested(fastPassEntitlement=" + this.fastPassEntitlement + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d0$c, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/d0$c;", "Lz8/d0;", "", "isNeededNicknameAnimation", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NicknameAnimationNeeded extends d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isNeededNicknameAnimation;

        public NicknameAnimationNeeded(boolean z10) {
            super(null);
            this.isNeededNicknameAnimation = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsNeededNicknameAnimation() {
            return this.isNeededNicknameAnimation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NicknameAnimationNeeded) && this.isNeededNicknameAnimation == ((NicknameAnimationNeeded) other).isNeededNicknameAnimation;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isNeededNicknameAnimation);
        }

        public String toString() {
            return "NicknameAnimationNeeded(isNeededNicknameAnimation=" + this.isNeededNicknameAnimation + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d0$d, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/d0$d;", "Lz8/d0;", "", "isCanChangeOpenTicketsAbility", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenTicketsAbilityCanChanged extends d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isCanChangeOpenTicketsAbility;

        public OpenTicketsAbilityCanChanged(boolean z10) {
            super(null);
            this.isCanChangeOpenTicketsAbility = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsCanChangeOpenTicketsAbility() {
            return this.isCanChangeOpenTicketsAbility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenTicketsAbilityCanChanged) && this.isCanChangeOpenTicketsAbility == ((OpenTicketsAbilityCanChanged) other).isCanChangeOpenTicketsAbility;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isCanChangeOpenTicketsAbility);
        }

        public String toString() {
            return "OpenTicketsAbilityCanChanged(isCanChangeOpenTicketsAbility=" + this.isCanChangeOpenTicketsAbility + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d0$e, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/d0$e;", "Lz8/d0;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TicketGroupSelected extends d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final TicketGroupV3 ticketGroup;

        public TicketGroupSelected(TicketGroupV3 ticketGroupV3) {
            super(null);
            this.ticketGroup = ticketGroupV3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketGroupV3 getTicketGroup() {
            return this.ticketGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketGroupSelected) && C4448t.a(this.ticketGroup, ((TicketGroupSelected) other).ticketGroup);
        }

        public int hashCode() {
            TicketGroupV3 ticketGroupV3 = this.ticketGroup;
            if (ticketGroupV3 == null) {
                return 0;
            }
            return ticketGroupV3.hashCode();
        }

        public String toString() {
            return "TicketGroupSelected(ticketGroup=" + this.ticketGroup + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d0$f, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/d0$f;", "Lz8/d0;", "LD7/g;", "getTicketInfo", "<init>", "(LD7/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LD7/g;", "()LD7/g;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TicketInfoRequested extends d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final GetTicketInfoResponseV7 getTicketInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketInfoRequested(GetTicketInfoResponseV7 getTicketInfo) {
            super(null);
            C4448t.f(getTicketInfo, "getTicketInfo");
            this.getTicketInfo = getTicketInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final GetTicketInfoResponseV7 getGetTicketInfo() {
            return this.getTicketInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketInfoRequested) && C4448t.a(this.getTicketInfo, ((TicketInfoRequested) other).getTicketInfo);
        }

        public int hashCode() {
            return this.getTicketInfo.hashCode();
        }

        public String toString() {
            return "TicketInfoRequested(getTicketInfo=" + this.getTicketInfo + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d0$g, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/d0$g;", "Lz8/d0;", "Lqa/I;", "ticketDetailViewType", "<init>", "(Lqa/I;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lqa/I;", "()Lqa/I;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ViewTypeDisplayed extends d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final I ticketDetailViewType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewTypeDisplayed(I ticketDetailViewType) {
            super(null);
            C4448t.f(ticketDetailViewType, "ticketDetailViewType");
            this.ticketDetailViewType = ticketDetailViewType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final I getTicketDetailViewType() {
            return this.ticketDetailViewType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewTypeDisplayed) && this.ticketDetailViewType == ((ViewTypeDisplayed) other).ticketDetailViewType;
        }

        public int hashCode() {
            return this.ticketDetailViewType.hashCode();
        }

        public String toString() {
            return "ViewTypeDisplayed(ticketDetailViewType=" + this.ticketDetailViewType + ")";
        }
    }

    public /* synthetic */ d0(C4440k c4440k) {
        this();
    }

    private d0() {
    }
}
