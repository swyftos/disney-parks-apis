package com.assaabloy.mobilekeys.api.internal.statistics;

import android.text.TextUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public class ai implements z {
    private static int a = 0;
    private static int b = 0;
    private static int e = 1;
    private static int i = 1;

    @NotNull
    private final z.b c;

    @NotNull
    private final Map<String, Object> d;

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    static {
        j();
        TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
        new c((byte) 0);
        int i2 = i + 43;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public ai(@NotNull z.b bVar, @NotNull Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(pairArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = bVar;
        this.d = MapsKt.toMap(pairArr);
    }

    static void j() {
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.z
    @NotNull
    public final Map<String, Object> h() {
        int i2 = e + 55;
        b = i2 % 128;
        if (i2 % 2 == 0) {
            return this.d;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.z
    @NotNull
    public final z.b i() {
        int i2 = e;
        z.b bVar = this.c;
        int i3 = i2 + 111;
        b = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 69 / 0;
        }
        return bVar;
    }
}
