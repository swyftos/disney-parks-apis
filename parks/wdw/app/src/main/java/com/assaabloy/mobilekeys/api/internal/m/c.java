package com.assaabloy.mobilekeys.api.internal.m;

import com.assaabloy.mobilekeys.common.c.e.h;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class c {

    static final class d extends Lambda implements Function1<Session, Unit> {
        public static final d d = new d();

        d() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            Session session = (Session) obj;
            Intrinsics.checkNotNullParameter(session, ResidentOffersDataFactory.EMPTY_STRING);
            session.close();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    static final class e<T> extends Lambda implements Function1<Session, T> {
        private /* synthetic */ Session b;
        private /* synthetic */ Function1<Session, T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super Session, ? extends T> function1, Session session) {
            super(1);
            this.d = function1;
            this.b = session;
        }

        public final /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((Session) obj, ResidentOffersDataFactory.EMPTY_STRING);
            return this.d.invoke(this.b);
        }
    }

    public static final <T> T a(@NotNull com.assaabloy.mobilekeys.api.internal.l.e.a aVar, @NotNull SessionParameters sessionParameters, @NotNull Function1<? super Session, ? extends T> function1) throws SessionException {
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(sessionParameters, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        Session sessionB = aVar.b(sessionParameters);
        return (T) h.b(sessionB, d.d, new e(function1, sessionB));
    }
}
