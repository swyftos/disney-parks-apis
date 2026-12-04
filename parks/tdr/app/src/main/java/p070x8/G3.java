package p070x8;

import A8.e0;
import D7.W;
import D7.g0;
import G7.F;
import O7.I0;
import O7.N;
import O7.p0;
import U7.C1946s;
import U7.e1;
import U7.l;
import h8.k;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.exceptions.TicketInfoNotFoundException;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import p079za.s;
import p079za.v;
import p8.q;

/* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 62\u00020\u0001:\u0001.B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010#\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0012¢\u0006\u0004\b%\u0010\u0014J%\u0010(\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lx8/G3;", "", "Lp8/q;", "ticketLogic", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "Li8/h;", "priorityPassLogic", "<init>", "(Lp8/q;LU7/l;Lh8/k;Li8/h;)V", "", "encryptTicketNo", "Ljava/lang/Exception;", "Lkotlin/Exception;", "k", "(Ljava/lang/String;)Ljava/lang/Exception;", "Lw8/b;", "i", "()Lw8/b;", "LO7/b;", "scene", "", "rowNum", "columnNum", "cell", "p", "(LO7/b;IILjava/lang/String;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "LO7/N;", "selectedPark", "Lta/f;", "scanType", "q", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LO7/N;Lta/f;)Lw8/b;", "h", "Lp8/s;", "ticketValidateResult", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Lp8/s;Lta/f;)Lw8/b;", "j", "(Ljava/lang/String;)Lw8/b;", "o", "(Lta/f;Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Lw8/b;", "a", "Lp8/q;", "b", "LU7/l;", "c", "Lh8/k;", "d", "Li8/h;", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final i8.h priorityPassLogic;

    /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketQRScanScreenActionCreator$clearTicket$1", f = "TicketQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(eVar);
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
            s.b(obj);
            return e0.a.a;
        }
    }

    /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketQRScanScreenActionCreator$fetchQPlatformLicense$1", f = "TicketQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return G3.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new e0.QPlatformLicenseFetched(G3.this.ticketLogic.j0());
        }
    }

    /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketQRScanScreenActionCreator$fetchTicketRelatedData$1", f = "TicketQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return G3.this.new d(this.l, eVar);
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
            s.b(obj);
            return new e0.TicketRelatedDataFetched(G3.this.k(this.l));
        }
    }

    /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketQRScanScreenActionCreator$registerTicketScanTicketGroup$1", f = "TicketQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ TicketInfoV7 k;
        final /* synthetic */ p8.s l;
        final /* synthetic */ G3 m;
        final /* synthetic */ p058ta.f n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(TicketInfoV7 ticketInfoV7, p8.s sVar, G3 g3, p058ta.f fVar, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.k = ticketInfoV7;
            this.l = sVar;
            this.m = g3;
            this.n = fVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.k, this.l, this.m, this.n, eVar);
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
            s.b(obj);
            boolean z = !e1.r(this.k);
            List<Date> listJ = e1.j(this.k, this.l);
            q qVar = this.m.ticketLogic;
            I0 i0 = I0.d;
            if (qVar.Y(z, i0, true, this.k, listJ)) {
                this.m.ticketLogic.W(new W(C1321q.e(new p0(this.k.fn(), i0.b(), z, listJ))));
            }
            this.m.ticketLogic.v0(true);
            v7.f.a.E1(this.m.ticketLogic.P());
            TicketInfoV7 ticketInfoV7 = this.k;
            p058ta.f fVar = this.n;
            if (e1.w(ticketInfoV7) || !e1.D(ticketInfoV7) || fVar.b()) {
                ticketInfoV7 = null;
            }
            Exception excK = ticketInfoV7 != null ? this.m.k(ticketInfoV7.fn()) : null;
            Date date = (Date) C1321q.n0(listJ);
            if (date == null) {
                date = new Date();
            }
            return new e0.UpdateSucceededTakeIn(new v(date, this.k.fn(), excK));
        }
    }

    /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketQRScanScreenActionCreator$updateTicketNextSelectionTime$1", f = "TicketQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ p058ta.f k;
        final /* synthetic */ G3 l;
        final /* synthetic */ TicketInfoV7 m;

        /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[p058ta.f.values().length];
                try {
                    iArr[p058ta.f.FASTPASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p058ta.f.PREMIER_ACCESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p058ta.f.PRIORITY_PASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(p058ta.f fVar, G3 g3, TicketInfoV7 ticketInfoV7, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.k = fVar;
            this.l = g3;
            this.m = ticketInfoV7;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            int i = a.a[this.k.ordinal()];
            if (i == 1) {
                l lVar = this.l.fastPassLogic;
                SbpAttractionSelectionTimeResponse sbpAttractionSelectionTimeResponseE = lVar.E(C1321q.e(this.m.fn()));
                if (sbpAttractionSelectionTimeResponseE != null) {
                    lVar.V(sbpAttractionSelectionTimeResponseE.Zm());
                }
            } else if (i == 2) {
                k kVar = this.l.premierAccessLogic;
                F fR = kVar.r(C1321q.e(this.m.fn()));
                if (fR != null) {
                    kVar.z(fR.a());
                }
            } else if (i == 3) {
                this.l.priorityPassLogic.t(this.l.priorityPassLogic.o(C1321q.e(this.m.fn())));
            }
            return e0.b.a;
        }
    }

    /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketQRScanScreenActionCreator$validateQRCode$1", f = "TicketQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ int k;
        final /* synthetic */ int l;
        final /* synthetic */ String m;
        final /* synthetic */ G3 n;
        final /* synthetic */ O7.b o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i, int i2, String str, G3 g3, O7.b bVar, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.k = i;
            this.l = i2;
            this.m = str;
            this.n = g3;
            this.o = bVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(this.k, this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.TicketInfoNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws TicketInfoNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            TicketInfoV7 ticketInfoV7A = this.n.ticketLogic.t(this.o, new g0(this.k, this.l, this.m)).a();
            if (ticketInfoV7A != null) {
                return new e0.UpdateTicketInfo(ticketInfoV7A, p8.s.b);
            }
            throw new TicketInfoNotFoundException();
        }
    }

    /* JADX INFO: compiled from: TicketQRScanScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TicketQRScanScreenActionCreator$validateTicket$1", f = "TicketQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ TicketInfoV7 l;
        final /* synthetic */ N m;
        final /* synthetic */ p058ta.f n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(TicketInfoV7 ticketInfoV7, N n, p058ta.f fVar, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.l = ticketInfoV7;
            this.m = n;
            this.n = fVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return G3.this.new h(this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new e0.UpdateValidateResult(G3.this.ticketLogic.A0(this.l, this.m, this.n));
        }
    }

    public G3(q ticketLogic, l fastPassLogic, k premierAccessLogic, i8.h priorityPassLogic) {
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(priorityPassLogic, "priorityPassLogic");
        this.ticketLogic = ticketLogic;
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.priorityPassLogic = priorityPassLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Exception k(final String encryptTicketNo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(O.d("QRScanScreenActionCreator", new Ka.a() { // from class: x8.E3
            @Override // Ka.a
            public final Object invoke() {
                return G3.l(this.a, encryptTicketNo);
            }
        }));
        arrayList.add(O.d("QRScanScreenActionCreator", new Ka.a() { // from class: x8.F3
            @Override // Ka.a
            public final Object invoke() {
                return G3.m(this.a);
            }
        }));
        return C1946s.k(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(G3 g3, String str) {
        g3.ticketLogic.x0(C1321q.e(str));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m(G3 g3) {
        g3.fastPassLogic.O(g3.fastPassLogic.z());
        return G.a;
    }

    public final ActionCreate h() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate i() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate j(String encryptTicketNo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        return new ActionCreate(new d(encryptTicketNo, null));
    }

    public final ActionCreate n(TicketInfoV7 ticketInfo, p8.s ticketValidateResult, p058ta.f scanType) {
        C1346t.f(ticketInfo, "ticketInfo");
        C1346t.f(ticketValidateResult, "ticketValidateResult");
        C1346t.f(scanType, "scanType");
        return new ActionCreate(new e(ticketInfo, ticketValidateResult, this, scanType, null));
    }

    public final ActionCreate o(p058ta.f scanType, TicketInfoV7 ticketInfo) {
        C1346t.f(scanType, "scanType");
        C1346t.f(ticketInfo, "ticketInfo");
        return new ActionCreate(new f(scanType, this, ticketInfo, null));
    }

    public final ActionCreate p(O7.b scene, int rowNum, int columnNum, String cell) {
        C1346t.f(scene, "scene");
        C1346t.f(cell, "cell");
        return new ActionCreate(new g(rowNum, columnNum, cell, this, scene, null));
    }

    public final ActionCreate q(TicketInfoV7 ticketInfo, N selectedPark, p058ta.f scanType) {
        C1346t.f(ticketInfo, "ticketInfo");
        C1346t.f(scanType, "scanType");
        return new ActionCreate(new h(ticketInfo, selectedPark, scanType, null));
    }
}
