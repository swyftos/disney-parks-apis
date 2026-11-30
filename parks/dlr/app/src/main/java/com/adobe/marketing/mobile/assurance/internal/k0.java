package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallback;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0003\u000f\u000b\u0011B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0011\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0004\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/k0;", "", "Lcom/adobe/marketing/mobile/assurance/internal/k0$b;", "listener", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/k0$b;)V", "Lae/j;", "Lcom/adobe/marketing/mobile/assurance/internal/k;", "workDispatcher", "(Lae/j;)V", "", "b", "()V", TextModalViewModel.CODE_POINT_EVENT, "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/k;)Z", "c", "Lae/j;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class k0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ae.j<k> workDispatcher;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/k0$b;", "", "Lcom/adobe/marketing/mobile/assurance/internal/k;", TextModalViewModel.CODE_POINT_EVENT, "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/k;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface b {
        void a(@NotNull k event);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/k0$c;", "Lae/j$c;", "Lcom/adobe/marketing/mobile/assurance/internal/k;", "Lcom/adobe/marketing/mobile/assurance/internal/i0;", "eventStitcher", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/i0;)V", "item", "", "b", "(Lcom/adobe/marketing/mobile/assurance/internal/k;)Z", "a", "Lcom/adobe/marketing/mobile/assurance/internal/i0;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class c implements ae.j.c<k> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final i0 eventStitcher;

        public c(@NotNull i0 i0Var) {
            Intrinsics.checkNotNullParameter(i0Var, "eventStitcher");
            this.eventStitcher = i0Var;
        }

        @Override // ae.j.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(@NotNull k item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (i0.INSTANCE.a(item) || item.b() != null) {
                try {
                    this.eventStitcher.onEvent(item);
                } catch (Exception e) {
                    ld.t.a("Assurance", "InboundEventQueueWorker", "Error while processing inbound event", e.getLocalizedMessage());
                }
                return true;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("Received a nonControl Assurance event.Ignoring processing of the inbound event - %s", Arrays.copyOf(new Object[]{item.toString()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            ld.t.f("Assurance", "InboundEventQueueWorker", str, new Object[0]);
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k0(@NotNull final b bVar) {
        this((ae.j<k>) new ae.j("InboundEventQueueWorker", new c(new i0(new AdobeCallback() { // from class: com.adobe.marketing.mobile.assurance.internal.j0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                bVar.a((k) obj);
            }
        }))));
        Intrinsics.checkNotNullParameter(bVar, "listener");
    }

    public final boolean a(@NotNull k event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (this.workDispatcher.getState() != ae.j.b.SHUTDOWN) {
            return this.workDispatcher.o(event);
        }
        ld.t.e("Assurance", "InboundEventQueueWorker", "Cannot queue event. Work dispatcher was shutdown.", new Object[0]);
        return false;
    }

    public final void b() {
        ae.j.b state = this.workDispatcher.getState();
        if (state == ae.j.b.NOT_STARTED) {
            this.workDispatcher.x();
            return;
        }
        ld.t.e("Assurance", "InboundEventQueueWorker", "Work dispatcher was already started and is in " + state + " state.", new Object[0]);
    }

    public final void c() {
        this.workDispatcher.w();
    }

    public k0(@NotNull ae.j<k> jVar) {
        Intrinsics.checkNotNullParameter(jVar, "workDispatcher");
        this.workDispatcher = jVar;
    }
}
