package p070x8;

import A8.N;
import C9.OnlineCheckInUiState;
import O7.v;
import U7.C1913Y0;
import android.content.Context;
import io.realm.W;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.LocationType;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.HotelCodeNotFoundException;
import jp.tokyodisneyresort.portalapp.exceptions.SmartKeyNotFoundException;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.x;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.K;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0012\u0018\u0000 M2\u00020\u0001:\u0001EB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0018¢\u0006\u0004\b(\u0010'J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u00101\u001a\u00020\f¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\f¢\u0006\u0004\b5\u0010\u0010J%\u00107\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u00106\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\f2\u0006\u00109\u001a\u00020\u0018¢\u0006\u0004\b:\u0010;J%\u0010>\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00180<¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b@\u0010\u0010J\u0017\u0010A\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\f¢\u0006\u0004\bD\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lx8/X2;", "Lk9/x;", "Le8/n;", "onlineCheckInLogic", "Lu8/b;", "videoDownloadLogic", "LS7/b;", "experienceShareLogic", "Lw7/U;", "gaTracker", "<init>", "(Le8/n;Lu8/b;LS7/b;Lw7/U;)V", "", "id", "Lw8/b;", "m", "(Ljava/lang/String;)Lw8/b;", "l", "x", "u", "()Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKey", "uuid", "", "major", "minor", "n", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Ljava/lang/String;II)Lw8/b;", "checkedInReceiptNo", "Lx8/q;", "checkInDevice", "o", "(Ljava/lang/String;Lx8/q;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "locationType", "i", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;)Lw8/b;", "h", "(I)Lw8/b;", "k", "Landroid/content/Context;", "context", "w", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Lw8/b;", "Lx8/A3;", "smartKeyVideo", "g", "(Landroid/content/Context;Lx8/A3;)Lw8/b;", "startPoint", "j", "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "smartKeyId", "y", "code", "p", "(Landroid/content/Context;ILjp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Lw8/b;", "noticeId", "s", "(Ljava/lang/String;I)Lw8/b;", "", "noticeIds", "t", "(Ljava/lang/String;Ljava/util/List;)Lw8/b;", "q", "f", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Lw8/b;", "textLog", "v", "a", "Le8/n;", "b", "Lu8/b;", "c", "LS7/b;", "d", "Lw7/U;", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class X2 implements x {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e8.n onlineCheckInLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final u8.b videoDownloadLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final S7.b experienceShareLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final U gaTracker;

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$deleteDownloadKeyLastModified$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ SmartKeyRealmObject l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(SmartKeyRealmObject smartKeyRealmObject, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.l = smartKeyRealmObject;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new b(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            e8.n nVar = X2.this.onlineCheckInLogic;
            SmartKeyRealmObject smartKeyRealmObject = this.l;
            String strL9 = smartKeyRealmObject != null ? smartKeyRealmObject.L9() : null;
            SmartKeyRealmObject smartKeyRealmObject2 = this.l;
            nVar.u(strL9, smartKeyRealmObject2 != null ? smartKeyRealmObject2.hn() : null);
            return N.f.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$downloadingSmartKeyAnim$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ SmartKeyVideo k;
        final /* synthetic */ X2 l;
        final /* synthetic */ Context m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(SmartKeyVideo smartKeyVideo, X2 x2, Context context, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.k = smartKeyVideo;
            this.l = x2;
            this.m = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(X2 x2, u8.c cVar, String str, String str2) {
            x2.videoDownloadLogic.o(cVar, str, str2);
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.SmartKeyNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws SmartKeyNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            K k = new K();
            SmartKeyVideo smartKeyVideo = this.k;
            final X2 x2 = this.l;
            Context context = this.m;
            SmartKeyRealmObject smartKey = smartKeyVideo.getSmartKey();
            if (smartKey == null) {
                throw new SmartKeyNotFoundException();
            }
            final String strS = C1913Y0.s(smartKey);
            final String strT = C1913Y0.t(smartKey);
            if (strS == null) {
                k.a = true;
            } else {
                for (final u8.c cVar : smartKeyVideo.b()) {
                    O.d("OnlineCheckInScreenActionCreator", new Ka.a() { // from class: x8.Y2
                        @Override // Ka.a
                        public final Object invoke() {
                            return X2.c.f(x2, cVar, strS, strT);
                        }
                    });
                    if (x2.onlineCheckInLogic.o(context, cVar, strS)) {
                        k.a = true;
                    }
                }
            }
            x2.gaTracker.N0(k.a, smartKey.hn());
            v7.f.a.v1(smartKey.hn(), smartKey.an(), smartKeyVideo.getIsVip(), !k.a);
            return new N.SmartKeyAnimDownloadCompleted(this.k);
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$getGuide$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.l = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new d(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new N.GuideGot(X2.this.onlineCheckInLogic.D(this.l));
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$getGuides$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ LocationType m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, LocationType locationType, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = locationType;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new e(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new N.GuidesGot(X2.this.onlineCheckInLogic.E(this.l, this.m));
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$getHotelRoomGuideRouteStep$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, String str2, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new f(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.SmartKeyNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws SmartKeyNotFoundException {
            W<HotelRoomGuideRoute> wMn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            SmartKeyRealmObject smartKeyRealmObjectK = X2.this.onlineCheckInLogic.K(this.l);
            if (smartKeyRealmObjectK != null && (wMn = smartKeyRealmObjectK.mn()) != null) {
                String str = this.m;
                for (HotelRoomGuideRoute hotelRoomGuideRoute : wMn) {
                    if (C1346t.a(hotelRoomGuideRoute.an(), str)) {
                        if (hotelRoomGuideRoute != null) {
                            return new N.HotelRoomGuideRouteGot(hotelRoomGuideRoute);
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            throw new SmartKeyNotFoundException();
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$getNotice$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.l = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new g(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new N.NoticeGot(X2.this.onlineCheckInLogic.G(this.l));
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$getOnlineCheckInUiState$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ X2 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, X2 x2, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = x2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.SmartKeyNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws SmartKeyNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            String str = this.k;
            if (str == null) {
                throw new SmartKeyNotFoundException();
            }
            SmartKeyRealmObject smartKeyRealmObjectK = this.l.onlineCheckInLogic.K(str);
            if (smartKeyRealmObjectK == null) {
                throw new SmartKeyNotFoundException();
            }
            OnlineCheckinGroup onlineCheckinGroupI = smartKeyRealmObjectK.getOwner() ? this.l.onlineCheckInLogic.I(smartKeyRealmObjectK.L9()) : null;
            return new N.OnlineCheckInUiStateGot(new OnlineCheckInUiState(smartKeyRealmObjectK, onlineCheckinGroupI, (onlineCheckinGroupI == null || !this.l.e(onlineCheckinGroupI)) ? C1321q.k() : this.l.experienceShareLogic.h()));
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$getSmartKeyActivity$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, Ca.e<? super i> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new i(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((i) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new N.SmartKeyActivityGot(X2.this.onlineCheckInLogic.K(this.l));
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$postCheckIn$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ SmartKeyRealmObject k;
        final /* synthetic */ String l;
        final /* synthetic */ int m;
        final /* synthetic */ int n;
        final /* synthetic */ X2 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(SmartKeyRealmObject smartKeyRealmObject, String str, int i, int i2, X2 x2, Ca.e<? super j> eVar) {
            super(1, eVar);
            this.k = smartKeyRealmObject;
            this.l = str;
            this.m = i;
            this.n = i2;
            this.o = x2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new j(this.k, this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((j) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.HotelCodeNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws HotelCodeNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            v vVarHn = this.k.hn();
            if (vVarHn == null) {
                throw new HotelCodeNotFoundException();
            }
            G7.n nVarP = this.o.onlineCheckInLogic.P(new D7.q(this.k.L9(), this.l, this.m, this.n, vVarHn.b()));
            this.o.onlineCheckInLogic.s0(this.k.getId(), nVarP);
            return new N.CheckInPosted(nVarP);
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$postCollectCheckIn$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ CheckInDevice m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, CheckInDevice checkInDevice, Ca.e<? super k> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = checkInDevice;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(X2 x2, String str, CheckInDevice checkInDevice) {
            x2.onlineCheckInLogic.Q(str, checkInDevice);
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new k(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((k) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            final X2 x2 = X2.this;
            final String str = this.l;
            final CheckInDevice checkInDevice = this.m;
            O.d("OnlineCheckInScreenActionCreator", new Ka.a() { // from class: x8.Z2
                @Override // Ka.a
                public final Object invoke() {
                    return X2.k.f(x2, str, checkInDevice);
                }
            });
            return N.f.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$postUnlockLog$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ Context k;
        final /* synthetic */ int l;
        final /* synthetic */ SmartKeyRealmObject m;
        final /* synthetic */ X2 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Context context, int i, SmartKeyRealmObject smartKeyRealmObject, X2 x2, Ca.e<? super l> eVar) {
            super(1, eVar);
            this.k = context;
            this.l = i;
            this.m = smartKeyRealmObject;
            this.n = x2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(X2 x2, D7.s sVar) {
            x2.onlineCheckInLogic.R(sVar);
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new l(this.k, this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((l) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            p032kotlin.jvm.internal.U u = p032kotlin.jvm.internal.U.a;
            String string = this.k.getString(R.string.label_smart_key_unlock_status_format);
            C1346t.e(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{p032kotlin.coroutines.jvm.internal.b.b(this.l)}, 1));
            C1346t.e(str, "format(...)");
            Date date = new Date();
            String string2 = this.k.getString(R.string.label_date_unlock_log);
            C1346t.e(string2, "getString(...)");
            final D7.s sVar = new D7.s(str, M.a(date, string2), this.m.L9(), String.valueOf(this.m.un()), this.m.in());
            final X2 x2 = this.n;
            O.d("OnlineCheckInScreenActionCreator", new Ka.a() { // from class: x8.a3
                @Override // Ka.a
                public final Object invoke() {
                    return X2.l.f(x2, sVar);
                }
            });
            return N.f.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$readAllUnreadOnlineCheckInNoticeIfNeeded$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(String str, Ca.e<? super m> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new m(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((m) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            X2.this.onlineCheckInLogic.S(this.l);
            return N.f.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$readOnlineCheckInNoticeIfNeeded$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str, int i, Ca.e<? super n> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new n(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((n) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            X2.this.onlineCheckInLogic.U(this.l, this.m);
            return N.f.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$readOnlineCheckInNoticeIfNeeded$2", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class o extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ List<Integer> k;
        final /* synthetic */ X2 l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(List<Integer> list, X2 x2, String str, Ca.e<? super o> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = x2;
            this.m = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new o(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((o) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            List<Integer> list = this.k;
            X2 x2 = this.l;
            String str = this.m;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                x2.onlineCheckInLogic.U(str, ((Number) it.next()).intValue());
            }
            return N.f.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$requestCheckInDevices$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class p extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        p(Ca.e<? super p> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new p(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((p) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            return new N.CheckInDevicesRequested(X2.this.onlineCheckInLogic.Y());
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$requestClientGeneralLogs$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class q extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(String str, Ca.e<? super q> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new q(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((q) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            X2.this.onlineCheckInLogic.Z(this.l);
            return N.f.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$requestDownloadKey$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class r extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ SmartKeyRealmObject k;
        final /* synthetic */ X2 l;
        final /* synthetic */ Context m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(SmartKeyRealmObject smartKeyRealmObject, X2 x2, Context context, Ca.e<? super r> eVar) {
            super(1, eVar);
            this.k = smartKeyRealmObject;
            this.l = x2;
            this.m = context;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new r(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((r) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.HotelCodeNotFoundException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.SmartKeyNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws SmartKeyNotFoundException, HotelCodeNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            SmartKeyRealmObject smartKeyRealmObject = this.k;
            if (smartKeyRealmObject == null) {
                throw new SmartKeyNotFoundException();
            }
            v vVarHn = smartKeyRealmObject.hn();
            if (vVarHn == null) {
                throw new HotelCodeNotFoundException();
            }
            G7.l lVarB0 = this.l.onlineCheckInLogic.b0(smartKeyRealmObject.L9(), vVarHn);
            this.l.onlineCheckInLogic.r0(this.m, smartKeyRealmObject, lVarB0);
            return new N.SmartKeyDataRequested(lVarB0);
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$requestOnlineCheckInUiState$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class s extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, Ca.e<? super s> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new s(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((s) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.SmartKeyNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws SmartKeyNotFoundException {
            W wK;
            OnlineCheckinGroup onlineCheckinGroupZm;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            SmartKeyRealmObject smartKeyRealmObjectK = X2.this.onlineCheckInLogic.K(this.l);
            if (smartKeyRealmObjectK == null) {
                throw new SmartKeyNotFoundException();
            }
            OnlineCheckinGroup onlineCheckinGroup = null;
            if (smartKeyRealmObjectK.getOwner() && (onlineCheckinGroupZm = X2.this.onlineCheckInLogic.c0(smartKeyRealmObjectK.L9()).Zm()) != null) {
                X2.this.onlineCheckInLogic.g0(onlineCheckinGroupZm);
                onlineCheckinGroup = onlineCheckinGroupZm;
            }
            if (onlineCheckinGroup == null || !X2.this.e(onlineCheckinGroup)) {
                wK = C1321q.k();
            } else {
                PartyGroupListResponse partyGroupListResponseN = X2.this.experienceShareLogic.n();
                X2.this.experienceShareLogic.b(partyGroupListResponseN);
                wK = partyGroupListResponseN.Zm();
            }
            return new N.OnlineCheckInUiStateRequested(new OnlineCheckInUiState(smartKeyRealmObjectK, onlineCheckinGroup, wK));
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.OnlineCheckInScreenActionCreator$unlockSmartKeyIfNeeded$1", f = "OnlineCheckInScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class t extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(String str, Ca.e<? super t> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return X2.this.new t(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((t) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p079za.s.b(obj);
            X2.this.onlineCheckInLogic.p0(this.l);
            return N.f.a;
        }
    }

    public X2(e8.n onlineCheckInLogic, u8.b videoDownloadLogic, S7.b experienceShareLogic, U gaTracker) {
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C1346t.f(videoDownloadLogic, "videoDownloadLogic");
        C1346t.f(experienceShareLogic, "experienceShareLogic");
        C1346t.f(gaTracker, "gaTracker");
        this.onlineCheckInLogic = onlineCheckInLogic;
        this.videoDownloadLogic = videoDownloadLogic;
        this.experienceShareLogic = experienceShareLogic;
        this.gaTracker = gaTracker;
    }

    public boolean e(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.c(this, onlineCheckinGroup);
    }

    public final ActionCreate f(SmartKeyRealmObject smartKey) {
        return new ActionCreate(new b(smartKey, null));
    }

    public final ActionCreate g(Context context, SmartKeyVideo smartKeyVideo) {
        C1346t.f(context, "context");
        C1346t.f(smartKeyVideo, "smartKeyVideo");
        return new ActionCreate(new c(smartKeyVideo, this, context, null));
    }

    public final ActionCreate h(int id) {
        return new ActionCreate(new d(id, null));
    }

    public final ActionCreate i(String id, LocationType locationType) {
        return new ActionCreate(new e(id, locationType, null));
    }

    public final ActionCreate j(String id, String startPoint) {
        C1346t.f(startPoint, "startPoint");
        return new ActionCreate(new f(id, startPoint, null));
    }

    public final ActionCreate k(int id) {
        return new ActionCreate(new g(id, null));
    }

    public final ActionCreate l(String id) {
        return new ActionCreate(new h(id, this, null));
    }

    public final ActionCreate m(String id) {
        C1346t.f(id, "id");
        return new ActionCreate(new i(id, null));
    }

    public final ActionCreate n(SmartKeyRealmObject smartKey, String uuid, int major, int minor) {
        C1346t.f(smartKey, "smartKey");
        C1346t.f(uuid, "uuid");
        return new ActionCreate(new j(smartKey, uuid, major, minor, this, null));
    }

    public final ActionCreate o(String checkedInReceiptNo, CheckInDevice checkInDevice) {
        C1346t.f(checkedInReceiptNo, "checkedInReceiptNo");
        C1346t.f(checkInDevice, "checkInDevice");
        return new ActionCreate(new k(checkedInReceiptNo, checkInDevice, null));
    }

    public final ActionCreate p(Context context, int code, SmartKeyRealmObject smartKey) {
        C1346t.f(context, "context");
        C1346t.f(smartKey, "smartKey");
        return new ActionCreate(new l(context, code, smartKey, this, null));
    }

    public final ActionCreate q(String id) {
        return new ActionCreate(new m(id, null));
    }

    @Override // p029k9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }

    public final ActionCreate s(String smartKeyId, int noticeId) {
        return new ActionCreate(new n(smartKeyId, noticeId, null));
    }

    public final ActionCreate t(String smartKeyId, List<Integer> noticeIds) {
        C1346t.f(noticeIds, "noticeIds");
        return new ActionCreate(new o(noticeIds, this, smartKeyId, null));
    }

    public final ActionCreate u() {
        return new ActionCreate(new p(null));
    }

    public final ActionCreate v(String textLog) {
        C1346t.f(textLog, "textLog");
        return new ActionCreate(new q(textLog, null));
    }

    public final ActionCreate w(Context context, SmartKeyRealmObject smartKey) {
        C1346t.f(context, "context");
        return new ActionCreate(new r(smartKey, this, context, null));
    }

    public final ActionCreate x(String id) {
        return new ActionCreate(new s(id, null));
    }

    public final ActionCreate y(String smartKeyId) {
        C1346t.f(smartKeyId, "smartKeyId");
        return new ActionCreate(new t(smartKeyId, null));
    }
}
