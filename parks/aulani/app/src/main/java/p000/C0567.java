package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖχχϖχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0567 extends AbstractQueue<C0582> implements Queue<C0582> {

    /* JADX INFO: renamed from: пппппп043F, reason: contains not printable characters */
    private final Context f2629043F;

    /* JADX INFO: renamed from: ппп043F043F043Fп, reason: contains not printable characters */
    public static final String f2628043F043F043F = C0441.m1557040F040F040F040F("\t]s1@\u0005!d2rUb%(\b\r", (char) (C0419.m1520046D046D046D() ^ 402053438), (char) (C0421.m1523046D046D046D046D() ^ (-2116079785)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)));

    /* JADX INFO: renamed from: п043Fп043F043F043Fп, reason: contains not printable characters */
    public static final String f2626043F043F043F043F = C0441.m1557040F040F040F040F(">:O8VfaoL\n\u001d\r", (char) (C0420.m1522046D046D() ^ 831682992), (char) (C0418.m1516046D046D046D() ^ 1672317502), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)));

    /* JADX INFO: renamed from: пп043F043F043F043Fп, reason: contains not printable characters */
    public static final String f2627043F043F043F043F = C0441.m1559040F040F040F("kpn`ohld\"[fehD[iTZN", (char) (C0418.m1516046D046D046D() ^ 1672317488), (char) (C0420.m1522046D046D() ^ 831682816));

    /* JADX INFO: renamed from: п043F043F043F043F043Fп, reason: contains not printable characters */
    public static final String f2625043F043F043F043F043F = C0441.m1559040F040F040F("@MI", (char) (C0420.m1522046D046D() ^ 831682980), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)));

    public C0567(Context context) {
        this.f2629043F = context;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        m2192040A040A040A().edit().clear().commit();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<C0582> iterator() {
        return (isEmpty() ? Collections.emptyList() : Arrays.asList(peek())).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return m2192040A040A040A().getString(C0441.m1559040F040F040F("mrtfibjb$Xgd_RbW", (char) (C0418.m1516046D046D046D() ^ 1672317494), (char) (C0420.m1522046D046D() ^ 831682816)), null) == null ? 0 : 1;
    }

    @Override // java.util.Queue
    /* JADX INFO: renamed from: Њ040A040A040A040AЊ040A, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean offer(C0582 c0582) {
        if (c0582 == null) {
            throw new IllegalArgumentException(C0441.m1559040F040F040F("Anij[i\\\u0019i\\ejWaSV\u000eRM[\nYW]\u0006II\u0005PXLM", (char) (C0418.m1516046D046D046D() ^ 1672317621), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        }
        if (!isEmpty()) {
            return false;
        }
        m2192040A040A040A().edit().putString(C0441.m1557040F040F040F040F("\t\u0010\u0010\u0004\r\b\u000e\bO\u0006\u0013\u0012\u0013\b\u0016\r", (char) (C0418.m1516046D046D046D() ^ 1672317556), (char) (C0421.m1523046D046D046D046D() ^ (-2116079747)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), c0582.m2255046C046C()).putString(C0441.m1559040F040F040F("<A?1815-r95.", (char) (C0420.m1522046D046D() ^ 831682960), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), c0582.m2254046C046C046C()).putString(C0441.m1557040F040F040F040F("\u0010\"3L\ft^?wb6M;`U\u0007r@\u001e", (char) (C0421.m1523046D046D046D046D() ^ (-2116079798)), (char) (C0418.m1516046D046D046D() ^ 1672317556), (char) (C0420.m1522046D046D() ^ 831682821)), c0582.m2256046C().toString()).commit();
        return true;
    }

    @Override // java.util.Queue
    /* JADX INFO: renamed from: Њ040AЊЊЊ040A040A, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0582 poll() {
        C0582 c0582Peek = peek();
        if (c0582Peek != null) {
            m2192040A040A040A().edit().remove(C0441.m1559040F040F040F("\")%\u0019&!#\u001dh\u001f(',!+\"", (char) (C0419.m1520046D046D046D() ^ 402053526), (char) (C0419.m1520046D046D046D() ^ 402053595))).remove(C0441.m1557040F040F040F040F("<CC7@;A;\u0003KID", (char) (C0421.m1523046D046D046D046D() ^ (-2116079680)), (char) (C0419.m1520046D046D046D() ^ 402053439), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)))).commit();
        }
        return c0582Peek;
    }

    /* JADX INFO: renamed from: ЊЊ040AЊЊ040A040A, reason: contains not printable characters */
    public SharedPreferences m2192040A040A040A() {
        return this.f2629043F.getSharedPreferences(C0441.m1559040F040F040F("fus", (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)), (char) (C0419.m1520046D046D046D() ^ 402053593)), 0);
    }

    @Override // java.util.Queue
    /* JADX INFO: renamed from: ЊЊЊЊЊ040A040A, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0582 peek() {
        String string = m2192040A040A040A().getString(C0441.m1559040F040F040F("Y``T]X^X VcbcXf]", (char) (C0418.m1516046D046D046D() ^ 1672317533), (char) (C0420.m1522046D046D() ^ 831682818)), null);
        String string2 = m2192040A040A040A().getString(C0441.m1559040F040F040F("\u0012\u0019\u0019\r\u0016\u0011\u0017\u0011X!\u001f\u001a", (char) (C0421.m1523046D046D046D046D() ^ (-2116079865)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), null);
        String string3 = m2192040A040A040A().getString(C0441.m1557040F040F040F040F("^eeYb]c]%`mnkIbrgoe", (char) (C0421.m1523046D046D046D046D() ^ (-2116079771)), (char) (C0419.m1520046D046D046D() ^ 402053494), (char) (C0418.m1516046D046D046D() ^ 1672317492)), null);
        if (string != null) {
            return new C0582(string2, string, InterfaceC0605.EnumC0606.m2297040A040A040A(string3));
        }
        return null;
    }
}
