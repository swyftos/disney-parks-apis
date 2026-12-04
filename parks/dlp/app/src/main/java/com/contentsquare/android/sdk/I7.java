package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class I7 {

    @NotNull
    public static final b a = b.a;

    public static final class a extends Lambda implements Function2<View, InterfaceC0153f8, AbstractC0119c4.a> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        public final Object invoke(Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter((View) obj, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter((InterfaceC0153f8) obj2, "<anonymous parameter 1>");
            return AbstractC0119c4.a.a;
        }
    }

    public static final class b extends Lambda implements Function2<View, G2, Unit> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        public final Object invoke(Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter((View) obj, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter((G2) obj2, "<anonymous parameter 1>");
            return Unit.INSTANCE;
        }
    }

    static {
        a aVar = a.a;
    }
}
