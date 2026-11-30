package w40;

import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0097\b\u0018\u0000 92\u00020\u0001:\u0003476BÅ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010(R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b+\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b,\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b-\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b/\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b0\u0010\u001aR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b1\u0010\u001aR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b2\u0010\u001aR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b3\u0010\u001aR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b4\u0010\u001aR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b5\u0010\u001aR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b6\u0010\u001aR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b7\u0010\u001aR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b8\u0010\u001a¨\u0006:"}, d2 = {"Lw40/l;", "", "", "order", "", "type", "subOrder", "moduleTitle", "segmentation", "oneSourceID", "section", "waitTime", "searchTime", "timeWindow", "reservationCreationTime", "displayPrice", "pricePer", "mustDo", "bookedEntitlementStatus", "partySizeMakeupData", "conflict", "conflictOneSourceId", "conflictTrigger", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", "Ljava/lang/String;", "r", "p", "setSubOrder", "(Ljava/lang/Integer;)V", "f", "o", "h", "n", "s", "m", "q", "l", "e", "k", "g", "a", "j", "b", "c", "d", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSList1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SList1.kt\ncom/disney/wdpro/recommender/core/model/SList1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
public /* data */ class l {
    private final String bookedEntitlementStatus;
    private final String conflict;
    private final String conflictOneSourceId;
    private final String conflictTrigger;
    private final String displayPrice;
    private final String moduleTitle;
    private final String mustDo;
    private final String oneSourceID;
    private final Integer order;
    private final String partySizeMakeupData;
    private final String pricePer;
    private final String reservationCreationTime;
    private final String searchTime;
    private final String section;
    private final String segmentation;
    private Integer subOrder;
    private final Integer timeWindow;
    private final String type;
    private final Integer waitTime;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0014R\u0018\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0014R\u0018\u0010#\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0014R\u0018\u0010$\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0014R\u0018\u0010&\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0014R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lw40/l$a;", "Ljava/io/Serializable;", "<init>", "()V", "Lw40/l;", "b", "()Lw40/l;", "", "order", "e", "(Ljava/lang/Integer;)Lw40/l$a;", "", "type", "g", "(Ljava/lang/String;)Lw40/l$a;", "section", "f", "c", "()Ljava/lang/String;", "Ljava/lang/Integer;", "Ljava/lang/String;", "subOrder", "moduleTitle", "segmentation", "oneSourceID", "waitTime", "searchTime", "timeWindow", "reservationCreationTime", "displayPrice", "", "pricePer", "Ljava/lang/Float;", "mustDo", "bookedEntitlementStatus", "partySizeMakeupData", "conflict", "conflictOneSourceId", "conflictTrigger", "", "Lw40/l$c;", "itinerarySListTypes", "Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class a implements Serializable {
        private List<? extends c> itinerarySListTypes;
        private Integer order;
        private Float pricePer;
        private Integer subOrder;
        private Integer timeWindow;
        private Integer waitTime;
        private String type = "";
        private String moduleTitle = "";
        private String segmentation = "";
        private String oneSourceID = "";
        private String section = "";
        private String searchTime = "";
        private String reservationCreationTime = "";
        private String displayPrice = "";
        private String mustDo = "";
        private String bookedEntitlementStatus = "";
        private String partySizeMakeupData = "";
        private String conflict = "";
        private String conflictOneSourceId = "";
        private String conflictTrigger = "";

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence d(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "it");
            return cVar.getValue();
        }

        public l b() {
            String str;
            Float f = this.pricePer;
            if (f != null) {
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f.floatValue())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                str = str2;
            } else {
                str = null;
            }
            Integer num = this.order;
            String strC = c();
            Integer num2 = this.subOrder;
            String str3 = this.moduleTitle;
            String strReplace$default = str3 != null ? StringsKt.replace$default(str3, ":", "", false, 4, (Object) null) : null;
            String str4 = this.segmentation;
            String str5 = this.oneSourceID;
            String str6 = this.section;
            String strReplace$default2 = str6 != null ? StringsKt.replace$default(str6, ":", "", false, 4, (Object) null) : null;
            Integer num3 = this.waitTime;
            String str7 = this.searchTime;
            String strReplace$default3 = str7 != null ? StringsKt.replace$default(str7, ":", "", false, 4, (Object) null) : null;
            Integer num4 = this.timeWindow;
            String str8 = this.reservationCreationTime;
            String strReplace$default4 = str8 != null ? StringsKt.replace$default(str8, ":", "", false, 4, (Object) null) : null;
            String str9 = this.displayPrice;
            String str10 = this.mustDo;
            String str11 = this.bookedEntitlementStatus;
            String strReplace$default5 = str11 != null ? StringsKt.replace$default(str11, ":", "", false, 4, (Object) null) : null;
            String str12 = this.partySizeMakeupData;
            String strReplace$default6 = str12 != null ? StringsKt.replace$default(str12, ":", "", false, 4, (Object) null) : null;
            String str13 = this.conflict;
            String strReplace$default7 = str13 != null ? StringsKt.replace$default(str13, ":", "", false, 4, (Object) null) : null;
            String str14 = this.conflictOneSourceId;
            String str15 = this.conflictTrigger;
            return new l(num, strC, num2, strReplace$default, str4, str5, strReplace$default2, num3, strReplace$default3, num4, strReplace$default4, str9, str, str10, strReplace$default5, strReplace$default6, strReplace$default7, str14, str15 != null ? StringsKt.replace$default(str15, ":", "", false, 4, (Object) null) : null);
        }

        public String c() {
            List<? extends c> list = this.itinerarySListTypes;
            String strJoinToString$default = list != null ? CollectionsKt.joinToString$default(list, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: w40.k
                public final Object invoke(Object obj) {
                    return l.a.d((l.c) obj);
                }
            }, 30, (Object) null) : null;
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
            String str = this.type;
            if (str != null) {
                return StringsKt.replace$default(str, ":", "", false, 4, (Object) null);
            }
            return null;
        }

        public a e(Integer order) {
            this.order = order;
            return this;
        }

        public a f(String section) {
            this.section = section;
            return this;
        }

        public a g(String type) {
            this.type = type;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b$\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lw40/l$c;", "", "", Constants.VALUE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "RES", "DPP", "PR", "VQ", "SB", "MO", "LL", "EA", "TSR", "OFFER", "ENTITLEMENT", "PH", "LINK", "DPI", "HELP", "EEXP", "RA", "NOTE", "QSR", "NSFP", "CD", "AUDIO_TOUR", "LOC", "CONFLICT", "WHY", "FNF", "TIPS", "ACCSBL", Conflict.UNKNOWN_CONFLICT_TYPE, "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c {
        RES("RES"),
        DPP("DPP"),
        PR("PR"),
        VQ("VQ"),
        SB("SB"),
        MO("MO"),
        LL("LL"),
        EA("EA"),
        TSR("TSR"),
        OFFER("OFFER"),
        ENTITLEMENT("ENTITLEMENT"),
        PH("PH"),
        LINK("LINK"),
        DPI("DPI"),
        HELP("HELP"),
        EEXP("EEXP"),
        RA("RA"),
        NOTE("NOTE"),
        QSR("QSR"),
        NSFP("NSFP"),
        CD("CD"),
        AUDIO_TOUR("AUDIO_TOUR"),
        LOC("LOC"),
        CONFLICT("CONFLICT"),
        WHY("WHY"),
        FNF("FNF"),
        TIPS("TIPS"),
        ACCSBL("ACCSBL"),
        UNKNOWN("");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        c(String str) {
            this.value = str;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public l(Integer num, String str, Integer num2, String str2, String str3, String str4, String str5, Integer num3, String str6, Integer num4, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.order = num;
        this.type = str;
        this.subOrder = num2;
        this.moduleTitle = str2;
        this.segmentation = str3;
        this.oneSourceID = str4;
        this.section = str5;
        this.waitTime = num3;
        this.searchTime = str6;
        this.timeWindow = num4;
        this.reservationCreationTime = str7;
        this.displayPrice = str8;
        this.pricePer = str9;
        this.mustDo = str10;
        this.bookedEntitlementStatus = str11;
        this.partySizeMakeupData = str12;
        this.conflict = str13;
        this.conflictOneSourceId = str14;
        this.conflictTrigger = str15;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getBookedEntitlementStatus() {
        return this.bookedEntitlementStatus;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getConflict() {
        return this.conflict;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getConflictOneSourceId() {
        return this.conflictOneSourceId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getConflictTrigger() {
        return this.conflictTrigger;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getDisplayPrice() {
        return this.displayPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof l)) {
            return false;
        }
        l lVar = (l) other;
        return Intrinsics.areEqual(getOrder(), lVar.getOrder()) && Intrinsics.areEqual(getType(), lVar.getType()) && Intrinsics.areEqual(getSubOrder(), lVar.getSubOrder()) && Intrinsics.areEqual(getModuleTitle(), lVar.getModuleTitle()) && Intrinsics.areEqual(getSegmentation(), lVar.getSegmentation()) && Intrinsics.areEqual(getOneSourceID(), lVar.getOneSourceID()) && Intrinsics.areEqual(getSection(), lVar.getSection()) && Intrinsics.areEqual(getWaitTime(), lVar.getWaitTime()) && Intrinsics.areEqual(getSearchTime(), lVar.getSearchTime()) && Intrinsics.areEqual(getTimeWindow(), lVar.getTimeWindow()) && Intrinsics.areEqual(getReservationCreationTime(), lVar.getReservationCreationTime()) && Intrinsics.areEqual(getDisplayPrice(), lVar.getDisplayPrice()) && Intrinsics.areEqual(getPricePer(), lVar.getPricePer()) && Intrinsics.areEqual(getMustDo(), lVar.getMustDo()) && Intrinsics.areEqual(getBookedEntitlementStatus(), lVar.getBookedEntitlementStatus()) && Intrinsics.areEqual(getPartySizeMakeupData(), lVar.getPartySizeMakeupData()) && Intrinsics.areEqual(getConflict(), lVar.getConflict()) && Intrinsics.areEqual(getConflictOneSourceId(), lVar.getConflictOneSourceId()) && Intrinsics.areEqual(getConflictTrigger(), lVar.getConflictTrigger());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getModuleTitle() {
        return this.moduleTitle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public String getMustDo() {
        return this.mustDo;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public String getOneSourceID() {
        return this.oneSourceID;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((getOrder() == null ? 0 : getOrder().hashCode()) * 31) + (getType() == null ? 0 : getType().hashCode())) * 31) + (getSubOrder() == null ? 0 : getSubOrder().hashCode())) * 31) + (getModuleTitle() == null ? 0 : getModuleTitle().hashCode())) * 31) + (getSegmentation() == null ? 0 : getSegmentation().hashCode())) * 31) + (getOneSourceID() == null ? 0 : getOneSourceID().hashCode())) * 31) + (getSection() == null ? 0 : getSection().hashCode())) * 31) + (getWaitTime() == null ? 0 : getWaitTime().hashCode())) * 31) + (getSearchTime() == null ? 0 : getSearchTime().hashCode())) * 31) + (getTimeWindow() == null ? 0 : getTimeWindow().hashCode())) * 31) + (getReservationCreationTime() == null ? 0 : getReservationCreationTime().hashCode())) * 31) + (getDisplayPrice() == null ? 0 : getDisplayPrice().hashCode())) * 31) + (getPricePer() == null ? 0 : getPricePer().hashCode())) * 31) + (getMustDo() == null ? 0 : getMustDo().hashCode())) * 31) + (getBookedEntitlementStatus() == null ? 0 : getBookedEntitlementStatus().hashCode())) * 31) + (getPartySizeMakeupData() == null ? 0 : getPartySizeMakeupData().hashCode())) * 31) + (getConflict() == null ? 0 : getConflict().hashCode())) * 31) + (getConflictOneSourceId() == null ? 0 : getConflictOneSourceId().hashCode())) * 31) + (getConflictTrigger() != null ? getConflictTrigger().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public Integer getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getPartySizeMakeupData() {
        return this.partySizeMakeupData;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getPricePer() {
        return this.pricePer;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public String getReservationCreationTime() {
        return this.reservationCreationTime;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getSearchTime() {
        return this.searchTime;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getSection() {
        return this.section;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public String getSegmentation() {
        return this.segmentation;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public Integer getSubOrder() {
        return this.subOrder;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public Integer getTimeWindow() {
        return this.timeWindow;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public Integer getWaitTime() {
        return this.waitTime;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
    public String toString() {
        String str;
        Integer order = getOrder();
        if (order != null) {
            str = order.intValue() + ":";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String type = getType();
        String moduleTitle = getModuleTitle();
        if (moduleTitle == null) {
            moduleTitle = "";
        }
        String segmentation = getSegmentation();
        Object subOrder = getSubOrder();
        if (subOrder == null) {
            subOrder = "";
        }
        String oneSourceID = getOneSourceID();
        String section = getSection();
        Object waitTime = getWaitTime();
        if (waitTime == null) {
            waitTime = "";
        }
        String searchTime = getSearchTime();
        if (searchTime == null) {
            searchTime = "";
        }
        Object timeWindow = getTimeWindow();
        if (timeWindow == null) {
            timeWindow = "";
        }
        String reservationCreationTime = getReservationCreationTime();
        String displayPrice = getDisplayPrice();
        String pricePer = getPricePer();
        if (pricePer == null) {
            pricePer = "";
        }
        String mustDo = getMustDo();
        return str + type + ":" + moduleTitle + ":" + segmentation + ":" + subOrder + ":" + oneSourceID + ":" + section + ":" + waitTime + ":" + searchTime + ":" + timeWindow + ":" + reservationCreationTime + ":" + displayPrice + ":" + pricePer + ":" + (mustDo != null ? mustDo : "") + ":" + getBookedEntitlementStatus() + ":" + getPartySizeMakeupData() + ":" + getConflict() + ":" + getConflictOneSourceId() + ":" + getConflictTrigger();
    }
}
