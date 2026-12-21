package com.braze.managers;

import android.content.Context;
import bo.app.j;
import bo.app.k2;
import bo.app.n;
import bo.app.x1;
import bo.app.z1;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.LocationProviderName;
import com.braze.models.IBrazeLocation;
import com.braze.support.BrazeLogger;
import java.util.EnumSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class a implements k2 {
    public static final b d = new b(null);
    private final z1 a;
    private final BrazeConfigurationProvider b;
    private n c;

    /* JADX INFO: renamed from: com.braze.managers.a$a, reason: collision with other inner class name */
    static final class C0003a extends Lambda implements Function0 {
        public static final C0003a b = new C0003a();

        C0003a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "***Location API not found. Please include android-sdk-location module***";
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: com.braze.managers.a$b$a, reason: collision with other inner class name */
        static final class C0004a extends Lambda implements Function0 {
            final /* synthetic */ Ref.ObjectRef b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0004a(Ref.ObjectRef objectRef) {
                super(0);
                this.b = objectRef;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Using location providers: " + this.b.element;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumSet a(BrazeConfigurationProvider brazeConfigurationProvider) {
            Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "appConfigurationProvider");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = EnumSet.of(LocationProviderName.PASSIVE, LocationProviderName.NETWORK);
            if (!brazeConfigurationProvider.getCustomLocationProviderNames().isEmpty()) {
                objectRef.element = brazeConfigurationProvider.getCustomLocationProviderNames();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new C0004a(objectRef), 2, (Object) null);
            }
            Object obj = objectRef.element;
            Intrinsics.checkNotNullExpressionValue(obj, "allowedLocationProviders");
            return (EnumSet) obj;
        }

        private b() {
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ IBrazeLocation b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(IBrazeLocation iBrazeLocation) {
            super(0);
            this.b = iBrazeLocation;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Invoked manualSetUserLocation for " + this.b;
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to log location recorded event.";
        }
    }

    static final class e extends Lambda implements Function1 {
        e() {
            super(1);
        }

        public final void a(IBrazeLocation iBrazeLocation) {
            Intrinsics.checkNotNullParameter(iBrazeLocation, "it");
            a.this.a(iBrazeLocation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((IBrazeLocation) obj);
            return Unit.INSTANCE;
        }
    }

    public a(Context context, z1 z1Var, BrazeConfigurationProvider brazeConfigurationProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1Var, "brazeManager");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "appConfigurationProvider");
        this.a = z1Var;
        this.b = brazeConfigurationProvider;
        n nVar = new n(context, d.a(brazeConfigurationProvider), brazeConfigurationProvider);
        this.c = nVar;
        if (nVar.a()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, C0003a.b, 2, (Object) null);
    }

    public boolean a(IBrazeLocation iBrazeLocation) {
        a aVar;
        Intrinsics.checkNotNullParameter(iBrazeLocation, "location");
        try {
            aVar = this;
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, aVar, BrazeLogger.Priority.V, (Throwable) null, new c(iBrazeLocation), 2, (Object) null);
                x1 x1VarA = j.h.a(iBrazeLocation);
                if (x1VarA == null) {
                    return true;
                }
                aVar.a.a(x1VarA);
                return true;
            } catch (Exception e2) {
                e = e2;
                BrazeLogger.INSTANCE.brazelog(aVar, BrazeLogger.Priority.E, e, d.b);
                return false;
            }
        } catch (Exception e3) {
            e = e3;
            aVar = this;
        }
    }

    public boolean a() {
        return this.c.a(new e());
    }
}
