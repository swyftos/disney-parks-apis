package p335z8;

import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: z8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestPreConfirmScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lz8/l;", "Lv8/a;", "<init>", "()V", "d", "c", "b", "a", "e", "Lz8/l$a;", "Lz8/l$b;", "Lz8/l$c;", "Lz8/l$d;", "Lz8/l$e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5805l implements p283v8.a {

    /* JADX INFO: renamed from: z8.l$a */
    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/l$a;", "Lz8/l;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC5805l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f61747a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.l$b */
    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/l$b;", "Lz8/l;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC5805l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f61748a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.l$c, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/l$c;", "Lz8/l;", "", "additionalSeat", "<init>", "(Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AdditionalSeatSet extends AbstractC5805l {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer additionalSeat;

        public AdditionalSeatSet(Integer num) {
            super(null);
            this.additionalSeat = num;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getAdditionalSeat() {
            return this.additionalSeat;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdditionalSeatSet) && C4448t.a(this.additionalSeat, ((AdditionalSeatSet) other).additionalSeat);
        }

        public int hashCode() {
            Integer num = this.additionalSeat;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "AdditionalSeatSet(additionalSeat=" + this.additionalSeat + ")";
        }
    }

    /* JADX INFO: renamed from: z8.l$d, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/l$d;", "Lz8/l;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "entryRequestSeatTypeInfo", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Initialized extends AbstractC5805l {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final EntryRequestSeatTypeInfo entryRequestSeatTypeInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(EntryRequestSeatTypeInfo entryRequestSeatTypeInfo) {
            super(null);
            C4448t.f(entryRequestSeatTypeInfo, "entryRequestSeatTypeInfo");
            this.entryRequestSeatTypeInfo = entryRequestSeatTypeInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestSeatTypeInfo getEntryRequestSeatTypeInfo() {
            return this.entryRequestSeatTypeInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialized) && C4448t.a(this.entryRequestSeatTypeInfo, ((Initialized) other).entryRequestSeatTypeInfo);
        }

        public int hashCode() {
            return this.entryRequestSeatTypeInfo.hashCode();
        }

        public String toString() {
            return "Initialized(entryRequestSeatTypeInfo=" + this.entryRequestSeatTypeInfo + ")";
        }
    }

    /* JADX INFO: renamed from: z8.l$e, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/l$e;", "Lz8/l;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "offerOption", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OfferOptionSelected extends AbstractC5805l {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final EntryRequestOfferOption offerOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferOptionSelected(EntryRequestOfferOption offerOption) {
            super(null);
            C4448t.f(offerOption, "offerOption");
            this.offerOption = offerOption;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestOfferOption getOfferOption() {
            return this.offerOption;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferOptionSelected) && C4448t.a(this.offerOption, ((OfferOptionSelected) other).offerOption);
        }

        public int hashCode() {
            return this.offerOption.hashCode();
        }

        public String toString() {
            return "OfferOptionSelected(offerOption=" + this.offerOption + ")";
        }
    }

    public /* synthetic */ AbstractC5805l(C4440k c4440k) {
        this();
    }

    private AbstractC5805l() {
    }
}
