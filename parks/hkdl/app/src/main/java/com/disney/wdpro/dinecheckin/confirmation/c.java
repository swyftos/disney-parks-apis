package com.disney.wdpro.dinecheckin.confirmation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/c;", "Landroidx/lifecycle/r1;", "Lyq/a;", "addWalkUpResponse", "", "H", "(Lyq/a;)V", "E", "()V", "G", "", "error", "F", "(Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Laq/a;", "Lcom/disney/wdpro/dinecheckin/confirmation/b;", "state", "Laq/a;", "Lyq/a;", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "stateLiveData", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInConfirmationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInConfirmationViewModel.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n136#2,9:280\n216#2:289\n217#2:291\n145#2:292\n1#3:290\n*S KotlinDebug\n*F\n+ 1 CheckInConfirmationViewModel.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel\n*L\n199#1:280,9\n199#1:289\n199#1:291\n199#1:292\n199#1:290\n*E\n"})
public final class c extends r1 {
    private yq.a addWalkUpResponse;
    private final CheckInSession checkInSession;
    private final aq.a<b> state;
    private static final a Companion = new a(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/c$a;", "", "<init>", "()V", "", "EMPTY_STRING", "Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final void E() {
        String strP = this.checkInSession.p();
        yq.a aVar = this.addWalkUpResponse;
        new jq.a.C0092a(null, null, strP, aVar != null ? aVar.getConfirmationNumber() : null, 3, null);
        throw null;
    }

    public final void F(Throwable error) {
        String strP = this.checkInSession.p();
        yq.a aVar = this.addWalkUpResponse;
        new jq.a.b(null, null, strP, aVar != null ? aVar.getConfirmationNumber() : null, error, 3, null);
        throw null;
    }

    public final void G() {
        String strP = this.checkInSession.p();
        yq.a aVar = this.addWalkUpResponse;
        new jq.a.c(null, null, strP, aVar != null ? aVar.getConfirmationNumber() : null, 3, null);
        throw null;
    }

    public final void H(yq.a addWalkUpResponse) {
        new jq.b.a(null, null, this.checkInSession.p(), this.checkInSession.j(), this.checkInSession.getQuestionnaireType().name(), 3, null);
        throw null;
    }

    public final m0<b> getStateLiveData() {
        return this.state;
    }
}
