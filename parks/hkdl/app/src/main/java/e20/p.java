package e20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0012\"\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Le20/p;", "", "Lc10/c;", "brazeHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "<init>", "(Lc10/c;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "", "", "a", "()Ljava/util/List;", "Le20/p$a;", "segmentGroup", "c", "(Le20/p$a;)Ljava/util/List;", "", "segmentGroups", "b", "([Le20/p$a;)Ljava/util/List;", "Lc10/c;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentationHelper.kt\ncom/disney/wdpro/park/helpers/SegmentationHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1563#2:71\n1634#2,3:72\n*S KotlinDebug\n*F\n+ 1 SegmentationHelper.kt\ncom/disney/wdpro/park/helpers/SegmentationHelper\n*L\n25#1:71\n25#1:72,3\n*E\n"})
public final class p {
    private final AuthenticationManager authenticationManager;
    private final c10.c brazeHelper;
    private final ProfileManager profileManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Le20/p$a;", "", "<init>", "(Ljava/lang/String;I)V", "BRAZE_DASHBOARD", "BRAZE_HUB", "PROFILE_AFFILIATIONS", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum a {
        BRAZE_DASHBOARD,
        BRAZE_HUB,
        PROFILE_AFFILIATIONS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.BRAZE_DASHBOARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.BRAZE_HUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.PROFILE_AFFILIATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public p(c10.c cVar, AuthenticationManager authenticationManager, ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        this.brazeHelper = cVar;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
    }

    private final List<String> a() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            return CollectionsKt.emptyList();
        }
        EnumSet affiliations = this.profileManager.getAffiliations(userSwid);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(affiliations, 10));
        Iterator it = affiliations.iterator();
        while (it.hasNext()) {
            arrayList.add(((Affiliations.Affiliation.AffiliationType) it.next()).getValue());
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<String> c(a segmentGroup) throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[segmentGroup.ordinal()];
        if (i == 1) {
            return this.brazeHelper.c();
        }
        if (i == 2) {
            return this.brazeHelper.f();
        }
        if (i == 3) {
            return a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<String> b(a... segmentGroups) {
        Intrinsics.checkNotNullParameter(segmentGroups, "segmentGroups");
        ArrayList arrayList = new ArrayList();
        for (a aVar : segmentGroups) {
            arrayList.addAll(c(aVar));
        }
        return arrayList;
    }
}
