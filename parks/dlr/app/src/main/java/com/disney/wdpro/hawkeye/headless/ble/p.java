package com.disney.wdpro.hawkeye.headless.ble;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/p;", "Ljava/lang/Exception;", "Lkotlin/Exception;", StringUtils.EMPTY, fp.a.MESSAGE_KEY, "<init>", "(Ljava/lang/String;)V", "c", "a", "b", "Lcom/disney/wdpro/hawkeye/headless/ble/p$a;", "Lcom/disney/wdpro/hawkeye/headless/ble/p$b;", "Lcom/disney/wdpro/hawkeye/headless/ble/p$c;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class p extends Exception {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/p$a;", "Lcom/disney/wdpro/hawkeye/headless/ble/p;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends p {

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super("Bluetooth not enabled", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/p$b;", "Lcom/disney/wdpro/hawkeye/headless/ble/p;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends p {

        @NotNull
        public static final b INSTANCE = new b();

        private b() {
            super("Location not enabled", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/p$c;", "Lcom/disney/wdpro/hawkeye/headless/ble/p;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends p {

        @NotNull
        public static final c INSTANCE = new c();

        private c() {
            super("Required Permissions not granted", null);
        }
    }

    public /* synthetic */ p(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private p(String str) {
        super(str);
    }
}
