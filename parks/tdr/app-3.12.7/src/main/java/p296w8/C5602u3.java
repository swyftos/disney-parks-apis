package p296w8;

import A7.EditTicketNameFormV3;
import Ca.e;
import java.io.IOException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p283v8.ActionCreate;
import p335z8.L;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NicknameChangeScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw8/u3;", "", "Lp8/C;", "ticketLogic", "<init>", "(Lp8/C;)V", "", "encryptTicketNo", "nickname", "Lv8/b;", "b", "(Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "c", "(Ljava/lang/String;)Lv8/b;", "d", "a", "Lp8/C;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5602u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    /* JADX INFO: renamed from: w8.u3$a */
    /* JADX INFO: compiled from: NicknameChangeScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NicknameChangeScreenActionCreator$changeNickname$1", f = "NicknameChangeScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59644j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f59645k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5602u3 f59646l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f59647m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, C5602u3 c5602u3, String str2, e<? super a> eVar) {
            super(1, eVar);
            this.f59645k = str;
            this.f59646l = c5602u3;
            this.f59647m = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.f59645k, this.f59646l, this.f59647m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f59644j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            this.f59646l.ticketLogic.D(this.f59647m, new EditTicketNameFormV3(this.f59645k));
            this.f59646l.ticketLogic.B(this.f59647m, this.f59645k);
            return new L.NicknameChanged(true);
        }
    }

    /* JADX INFO: renamed from: w8.u3$b */
    /* JADX INFO: compiled from: NicknameChangeScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NicknameChangeScreenActionCreator$getInitNickname$1", f = "NicknameChangeScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59648j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59650l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, e<? super b> eVar) {
            super(1, eVar);
            this.f59650l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5602u3.this.new b(this.f59650l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59648j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new L.NicknameInit(C5602u3.this.ticketLogic.O(this.f59650l));
        }
    }

    /* JADX INFO: renamed from: w8.u3$c */
    /* JADX INFO: compiled from: NicknameChangeScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NicknameChangeScreenActionCreator$updateNickname$1", f = "NicknameChangeScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59651j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f59652k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, e<? super c> eVar) {
            super(1, eVar);
            this.f59652k = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new c(this.f59652k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59651j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new L.NicknameUpdated(this.f59652k);
        }
    }

    public C5602u3(C ticketLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        this.ticketLogic = ticketLogic;
    }

    public final ActionCreate b(String encryptTicketNo, String nickname) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(nickname, "nickname");
        return new ActionCreate(new a(nickname, this, encryptTicketNo, null));
    }

    public final ActionCreate c(String encryptTicketNo) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        return new ActionCreate(new b(encryptTicketNo, null));
    }

    public final ActionCreate d(String nickname) {
        C4448t.f(nickname, "nickname");
        return new ActionCreate(new c(nickname, null));
    }
}
