package m60;

import com.google.common.collect.i1;
import com.google.common.collect.u;
import com.newrelic.agent.android.instrumentation.Instrumented;
import i50.GuestName;
import i50.V3LinkedGuest;
import java.util.Comparator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lm60/e;", "", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nLinkedGuestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkedGuestUtils.kt\ncom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,292:1\n295#2,2:293\n774#2:295\n865#2,2:296\n1491#2:298\n1516#2,3:299\n1519#2,3:309\n1869#2:312\n1869#2:313\n1870#2:315\n1870#2:316\n1491#2:317\n1516#2,3:318\n1519#2,3:328\n1869#2:331\n1878#2,3:332\n1870#2:335\n1056#2:336\n1563#2:337\n1634#2,3:338\n1563#2:341\n1634#2,3:342\n382#3,7:302\n382#3,7:321\n1#4:314\n*S KotlinDebug\n*F\n+ 1 LinkedGuestUtils.kt\ncom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils\n*L\n115#1:293,2\n128#1:295\n128#1:296,2\n131#1:298\n131#1:299,3\n131#1:309,3\n134#1:312\n135#1:313\n135#1:315\n134#1:316\n149#1:317\n149#1:318,3\n149#1:328,3\n153#1:331\n154#1:332,3\n153#1:335\n160#1:336\n167#1:337\n167#1:338,3\n168#1:341\n168#1:342,3\n131#1:302,7\n149#1:321,7\n*E\n"})
public class e {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: m60.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lm60/e$a;", "", "<init>", "()V", "Ljava/util/Comparator;", "Li50/m;", "b", "()Ljava/util/Comparator;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int c(i50.m mVar, i50.m mVar2) {
            String lowerCase;
            String lowerCase2;
            String lowerCase3;
            String firstName;
            String firstName2;
            String lastName;
            String lastName2;
            u uVarK = u.k();
            Boolean isPrimaryGuest = mVar.getIsPrimaryGuest();
            boolean zBooleanValue = isPrimaryGuest != null ? isPrimaryGuest.booleanValue() : false;
            Boolean isPrimaryGuest2 = mVar2.getIsPrimaryGuest();
            u uVarI = uVarK.i(zBooleanValue, isPrimaryGuest2 != null ? isPrimaryGuest2.booleanValue() : false);
            boolean z = mVar instanceof V3LinkedGuest;
            String lowerCase4 = null;
            V3LinkedGuest v3LinkedGuest = z ? (V3LinkedGuest) mVar : null;
            String packageReservationNumber = v3LinkedGuest != null ? v3LinkedGuest.getPackageReservationNumber() : null;
            boolean z2 = mVar2 instanceof V3LinkedGuest;
            V3LinkedGuest v3LinkedGuest2 = z2 ? (V3LinkedGuest) mVar2 : null;
            u uVarG = uVarI.g(packageReservationNumber, v3LinkedGuest2 != null ? v3LinkedGuest2.getPackageReservationNumber() : null, i1.d().e());
            V3LinkedGuest v3LinkedGuest3 = z ? (V3LinkedGuest) mVar : null;
            Integer packageIndexCount = v3LinkedGuest3 != null ? v3LinkedGuest3.getPackageIndexCount() : null;
            V3LinkedGuest v3LinkedGuest4 = z2 ? (V3LinkedGuest) mVar2 : null;
            u uVarG2 = uVarG.g(packageIndexCount, v3LinkedGuest4 != null ? v3LinkedGuest4.getPackageIndexCount() : null, i1.d().e());
            GuestName guestName = mVar.getGuestName();
            if (guestName == null || (lastName2 = guestName.getLastName()) == null) {
                lowerCase = null;
            } else {
                lowerCase = lastName2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            GuestName guestName2 = mVar2.getGuestName();
            if (guestName2 == null || (lastName = guestName2.getLastName()) == null) {
                lowerCase2 = null;
            } else {
                lowerCase2 = lastName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            u uVarG3 = uVarG2.g(lowerCase, lowerCase2, i1.d().e());
            GuestName guestName3 = mVar.getGuestName();
            if (guestName3 == null || (firstName2 = guestName3.getFirstName()) == null) {
                lowerCase3 = null;
            } else {
                lowerCase3 = firstName2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            }
            GuestName guestName4 = mVar2.getGuestName();
            if (guestName4 != null && (firstName = guestName4.getFirstName()) != null) {
                lowerCase4 = firstName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            }
            return uVarG3.g(lowerCase3, lowerCase4, i1.d().e()).j();
        }

        public final Comparator<i50.m> b() {
            return new Comparator() { // from class: m60.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return e.Companion.c((i50.m) obj, (i50.m) obj2);
                }
            };
        }

        private Companion() {
        }
    }
}
