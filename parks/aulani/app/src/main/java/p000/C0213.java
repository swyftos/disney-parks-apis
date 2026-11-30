package p000;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventReceiver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδαααδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0213<ListenerType> implements EventReceiver {

    /* JADX INFO: renamed from: њ045A045Aњњ045A045A, reason: contains not printable characters */
    private ListenerType f748045A045A045A045A;

    /* JADX INFO: renamed from: њ045Aњ045Aњ045A045A, reason: contains not printable characters */
    private final EventReceivedCallback<ListenerType> f749045A045A045A045A;

    /* JADX INFO: renamed from: њњ045Aњњ045A045A, reason: contains not printable characters */
    private final C0591 f750045A045A045A;

    /* JADX INFO: renamed from: њњњ045Aњ045A045A, reason: contains not printable characters */
    private final Class<?> f751045A045A045A;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδαααδ$EventReceivedCallback */
    public interface EventReceivedCallback<T> {
        void eventReceived(T t, Object obj);
    }

    public C0213(Context context, Class<?> cls, EventReceivedCallback<ListenerType> eventReceivedCallback) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("\u000e\u001c\u001b\u0016\u0012\u000b\b\u001a\u000e\u0013\u0011d\u0010\u000e\u0013\u0003\u0015\u0010", (char) (C0420.m1522046D046D() ^ 831682855), (char) (C0421.m1523046D046D046D046D() ^ (-2116079625)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        Intrinsics.checkParameterIsNotNull(cls, C0441.m1557040F040F040F040F("@RBLS#MCVW", (char) (C0418.m1516046D046D046D() ^ 1672317581), (char) (C0419.m1520046D046D046D() ^ 402053508), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(eventReceivedCallback, C0441.m1557040F040F040F040F("AQ?GL);89<H64\u0012/98-+,3", (char) (C0421.m1523046D046D046D046D() ^ (-2116079623)), (char) (C0420.m1522046D046D() ^ 831682873), (char) (C0420.m1522046D046D() ^ 831682817)));
        this.f751045A045A045A = cls;
        this.f749045A045A045A045A = eventReceivedCallback;
        C0591 c0591M2270040A040A = C0591.m2270040A040A(context.getApplicationContext());
        Intrinsics.checkExpressionValueIsNotNull(c0591M2270040A040A, C0441.m1557040F040F040F040F("U7\u0016\u0019%Fp\bHX7y\\r\u0006\u0013V\u0004\u0017\u0001u\"\u001b:懂\\\"(=&m*50C&^\u0018Nj\u0017\u001fZn\"^X\u0016\u007f9", (char) (C0418.m1516046D046D046D() ^ 1672317627), (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0420.m1522046D046D() ^ 831682819)));
        this.f750045A045A045A = c0591M2270040A040A;
    }

    public void onEvent(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, C0441.m1559040F040F040F("dtfno", (char) (C0420.m1522046D046D() ^ 831683069), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        ListenerType listenertype = this.f748045A045A045A045A;
        if (listenertype != null) {
            this.f749045A045A045A045A.eventReceived(listenertype, obj);
        }
    }

    public void registerReceiver(ListenerType listenertype) {
        this.f748045A045A045A045A = listenertype;
        this.f750045A045A045A.m2273040A040A(this, this.f751045A045A045A);
    }

    public void unregisterReceiver() {
        this.f748045A045A045A045A = null;
        this.f750045A045A045A.m2274040A040A(this, this.f751045A045A045A);
    }
}
