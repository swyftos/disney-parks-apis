package gr;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import au.x;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.service.model.Profile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.o;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u0002J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J!\u0010$\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0000¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0&H\u0000¢\u0006\u0004\b+\u0010)J1\u0010/\u001a\u00020\u00062\u0006\u0010,\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u00042\n\b\u0002\u0010.\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\u0017J\u0017\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b3\u0010\u0017J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0015J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\u0015J\r\u00106\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u0015J\r\u00107\u001a\u00020\u0006¢\u0006\u0004\b7\u0010\u0015R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010>\u001a\b\u0012\u0004\u0012\u00020'0=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR \u0010B\u001a\b\u0012\u0004\u0012\u00020*0=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010AR\u0016\u0010,\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010WR2\u0010Z\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0Xj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t`Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010_R\u0016\u0010`\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\u0018\u0010.\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010DR\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006d"}, d2 = {"Lgr/g;", "Landroidx/lifecycle/r1;", "", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$b;", "", "locationPermissionGranted", "", "W", "(Z)V", "Lyq/b;", "waitTime", "L", "(Lyq/b;)Z", "", "partySize", "isFirstTime", "H", "(IZ)V", "G", "()Lyq/b;", "E", "()V", "M", "(I)V", "F", "X", "T", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "V", "()Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "P", "N", "", HKDLProfileWebServices.WEB_MESSAGE_PARAM_ERROR_DESCRIPTION, "Lmq/b;", "errorType", "O", "(Ljava/lang/String;Lmq/b;)V", "Landroidx/lifecycle/m0;", "Lir/d;", "K", "()Landroidx/lifecycle/m0;", "Lir/b;", "J", "facilityId", "isLocationPermissionGranted", "completionDeepLink", "U", "(Ljava/lang/String;IZLjava/lang/String;)V", "currentValue", "C", "f", "onContinueCtaClicked", "R", "S", "Q", "Lcom/disney/wdpro/commons/n;", "appConfiguration", "Lcom/disney/wdpro/commons/n;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Laq/a;", "stateLiveData", "Laq/a;", "getStateLiveData$dinecheckin_release", "()Laq/a;", "ctaLiveData", "getCtaLiveData$dinecheckin_release", "Ljava/lang/String;", "Lau/x;", "finderItem", "Lau/x;", "Lwq/e;", "locationSettings", "Lwq/e;", "Lyq/d;", "waitTimesResponse", "Lyq/d;", "Lyq/c;", "conflictingReservation", "Lyq/c;", "Lcom/disney/wdpro/service/model/Profile;", "profile", "Lcom/disney/wdpro/service/model/Profile;", "Lkotlin/Lazy;", "loaderModel", "Lkotlin/Lazy;", "I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "waitTimesHashMap", "Ljava/util/HashMap;", "waitTimeFiltered", "Lyq/b;", "oldWaitTimeFiltered", "Z", "isPartySizeSelected", "", "distanceInMeters", "Ljava/lang/Float;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1041:1\n774#2:1042\n865#2,2:1043\n2423#2,14:1045\n*S KotlinDebug\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel\n*L\n329#1:1042\n329#1:1043,2\n331#1:1045,14\n*E\n"})
public final class g extends r1 implements WaitTimeStepperNumberPicker.b {
    private final n appConfiguration;
    private final CheckInSession checkInSession;
    private String completionDeepLink;
    private yq.c conflictingReservation;
    private final aq.a<ir.b> ctaLiveData;
    private Float distanceInMeters;
    private String facilityId;
    private x finderItem;
    private boolean isLocationPermissionGranted;
    private boolean isPartySizeSelected;
    private final Lazy<Object> loaderModel;
    private wq.e locationSettings;
    private yq.b oldWaitTimeFiltered;
    private int partySize;
    private Profile profile;
    private final aq.a<ir.d> stateLiveData;
    private yq.b waitTimeFiltered;
    private HashMap<Integer, yq.b> waitTimesHashMap;
    private yq.d waitTimesResponse;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[yq.b.a.values().length];
            try {
                iArr[yq.b.a.Capacity.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yq.b.a.Operating.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void E() {
        s1.a(this);
        throw null;
    }

    private final void F(int partySize) {
        I(this, partySize, false, 2, null);
        X();
    }

    private final yq.b G() {
        yq.d dVar = this.waitTimesResponse;
        Object next = null;
        if (dVar == null) {
            return null;
        }
        ArrayList<yq.b> arrayListA = dVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            if (L((yq.b) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int quotedWaitTime = ((yq.b) next).getQuotedWaitTime();
                do {
                    Object next2 = it.next();
                    int quotedWaitTime2 = ((yq.b) next2).getQuotedWaitTime();
                    if (quotedWaitTime > quotedWaitTime2) {
                        next = next2;
                        quotedWaitTime = quotedWaitTime2;
                    }
                } while (it.hasNext());
            }
        }
        return (yq.b) next;
    }

    private final void H(int partySize, boolean isFirstTime) {
        yq.b bVar = this.waitTimeFiltered;
        yq.b bVar2 = null;
        this.oldWaitTimeFiltered = (bVar != null ? bVar.getStatus() : null) != yq.b.a.Operating ? null : this.waitTimeFiltered;
        if (isFirstTime) {
            if (this.waitTimesHashMap.containsKey(Integer.valueOf(partySize)) && L(this.waitTimesHashMap.get(Integer.valueOf(partySize)))) {
                bVar2 = this.waitTimesHashMap.get(Integer.valueOf(partySize));
            } else {
                yq.b bVarG = G();
                if (bVarG != null) {
                    int partySize2 = bVarG.getPartySize();
                    this.partySize = partySize2;
                    bVar2 = this.waitTimesHashMap.get(Integer.valueOf(partySize2));
                }
            }
        } else if (this.waitTimesHashMap.containsKey(Integer.valueOf(partySize))) {
            bVar2 = this.waitTimesHashMap.get(Integer.valueOf(partySize));
        }
        this.waitTimeFiltered = bVar2;
    }

    static /* synthetic */ void I(g gVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        gVar.H(i, z);
    }

    private final boolean L(yq.b waitTime) {
        if (waitTime == null || waitTime.getStatus() != yq.b.a.Operating || waitTime.getQuotedWaitTime() < 5) {
            return false;
        }
        waitTime.getQuotedWaitTime();
        throw null;
    }

    private final void M(int partySize) {
        F(partySize);
        this.partySize = partySize;
        s1.a(this);
        throw null;
    }

    private final void N() {
        throw null;
    }

    private final void O(String errorDescription, mq.b errorType) {
        throw null;
    }

    private final void P() {
        throw null;
    }

    private final void T() {
        this.ctaLiveData.setValue(ir.b.a.INSTANCE);
    }

    private final CheckInSession V() {
        x xVar;
        try {
            wq.e eVar = this.locationSettings;
            if (eVar == null || this.waitTimesResponse == null || (xVar = this.finderItem) == null) {
                O(null, mq.b.CreateSessionError);
                return null;
            }
            if (eVar == null || xVar == null) {
                return null;
            }
            CheckInSession checkInSession = this.checkInSession;
            checkInSession.Z(null);
            checkInSession.m0(this.waitTimesResponse);
            checkInSession.k0(this.waitTimeFiltered);
            checkInSession.h0(this.profile);
            checkInSession.i0(gq.d.a(this.appConfiguration));
            checkInSession.Y(this.conflictingReservation);
            checkInSession.V(this.completionDeepLink);
            checkInSession.n0(this.distanceInMeters);
            checkInSession.P(xVar, eVar, null, hq.b.WALK_UP);
            return checkInSession;
        } catch (IllegalStateException e) {
            O(o.a(e), mq.b.CreateSessionError);
            return null;
        }
    }

    private final void W(boolean locationPermissionGranted) {
        this.stateLiveData.setValue(new ir.d.c((com.disney.wdpro.commons.adapter.g) this.loaderModel.getValue()));
        s1.a(this);
        throw null;
    }

    private final void X() {
        yq.b bVar = this.waitTimeFiltered;
        if (bVar != null) {
            int i = a.$EnumSwitchMapping$0[bVar.getStatus().ordinal()];
            if (i == 1) {
                T();
            } else {
                if (i == 2) {
                    bVar.getQuotedWaitTime();
                    throw null;
                }
                this.ctaLiveData.setValue(ir.b.a.INSTANCE);
            }
        } else {
            T();
        }
        this.stateLiveData.setValue(null);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker.b
    public void C(int currentValue) {
        M(currentValue);
    }

    public final m0<ir.b> J() {
        return this.ctaLiveData;
    }

    public final m0<ir.d> K() {
        return this.stateLiveData;
    }

    public final void Q() {
        new kq.a.c(null, null, this.facilityId, 3, null);
        throw null;
    }

    public final void R() {
        new kq.a.C0094a(null, null, this.facilityId, 3, null);
        throw null;
    }

    public final void S() {
        new kq.a.b(null, null, this.facilityId, 3, null);
        throw null;
    }

    public final void U(String facilityId, int partySize, boolean isLocationPermissionGranted, String completionDeepLink) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.facilityId = facilityId;
        if (partySize == 0) {
            this.isPartySizeSelected = false;
            throw null;
        }
        this.isPartySizeSelected = true;
        this.partySize = partySize;
        P();
        this.completionDeepLink = completionDeepLink;
        this.isLocationPermissionGranted = isLocationPermissionGranted;
        E();
        W(isLocationPermissionGranted);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker.b
    public void f(int currentValue) {
        M(currentValue);
    }

    public final void onContinueCtaClicked() {
        N();
        if (V() != null) {
            throw null;
        }
        s1.a(this);
        throw null;
    }
}
