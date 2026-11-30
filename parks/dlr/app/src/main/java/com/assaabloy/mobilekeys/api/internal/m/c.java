package com.assaabloy.mobilekeys.api.internal.m;

import com.assaabloy.mobilekeys.common.c.e.h;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {

    static final class d extends Lambda implements Function1<Session, Unit> {
        public static final d d = new d();

        d() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            Session session = (Session) obj;
            Intrinsics.checkNotNullParameter(session, "");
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
            Intrinsics.checkNotNullParameter((Session) obj, "");
            return this.d.invoke(this.b);
        }
    }

    public static final <T> T a(@NotNull com.assaabloy.mobilekeys.api.internal.l.e.a aVar, @NotNull SessionParameters sessionParameters, @NotNull Function1<? super Session, ? extends T> function1) throws SessionException {
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(sessionParameters, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Session sessionB = aVar.b(sessionParameters);
        return (T) h.b(sessionB, d.d, new e(function1, sessionB));
    }
}
