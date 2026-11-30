package com.threatmetrix.TrustDefender;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jivesoftware.smackx.xhtmlim.XHTMLText;

/* JADX INFO: loaded from: classes6.dex */
public final class dgdggd {

    /* JADX INFO: renamed from: b04270427Ч042704270427, reason: contains not printable characters */
    public static int f1214b04270427042704270427 = 0;

    /* JADX INFO: renamed from: b0427Ч0427042704270427, reason: contains not printable characters */
    public static int f1215b04270427042704270427 = 73;

    /* JADX INFO: renamed from: bЧ04270427042704270427, reason: contains not printable characters */
    public static int f1217b04270427042704270427 = 1;

    /* JADX INFO: renamed from: bЧЧ0427042704270427, reason: contains not printable characters */
    public static int f1219b0427042704270427 = 2;

    /* JADX INFO: renamed from: b0427ЧЧ042704270427, reason: contains not printable characters */
    private static final dddggd f1216b0427042704270427 = new dddggd();

    /* JADX INFO: renamed from: bЧ0427Ч042704270427, reason: contains not printable characters */
    private static final gddggd f1218b0427042704270427 = new gddggd();

    public static final class dddggd implements Window.Callback {

        /* JADX INFO: renamed from: b04150415041504150415Е, reason: contains not printable characters */
        public static int f1220b04150415041504150415 = 2;

        /* JADX INFO: renamed from: b041504150415Е0415Е, reason: contains not printable characters */
        private static final String f1221b0415041504150415;

        /* JADX INFO: renamed from: b04150415Е04150415Е, reason: contains not printable characters */
        private static String f1222b0415041504150415 = null;

        /* JADX INFO: renamed from: b0415Е041504150415Е, reason: contains not printable characters */
        public static int f1223b0415041504150415 = 47;

        /* JADX INFO: renamed from: bЕ0415041504150415Е, reason: contains not printable characters */
        public static int f1224b0415041504150415 = 0;

        /* JADX INFO: renamed from: bЕ04150415ЕЕЕ, reason: contains not printable characters */
        private static final String f1225b04150415;

        /* JADX INFO: renamed from: bЕ0415Е04150415Е, reason: contains not printable characters */
        private static int f1226b041504150415 = 0;

        /* JADX INFO: renamed from: bЕЕ041504150415Е, reason: contains not printable characters */
        private static int f1227b041504150415 = 0;

        /* JADX INFO: renamed from: bЕЕЕЕЕ0415, reason: contains not printable characters */
        public static int f1228b0415 = 1;

        /* JADX INFO: renamed from: b04150415ЕЕ0415Е, reason: contains not printable characters */
        private final String f1232b041504150415;

        /* JADX INFO: renamed from: b0415Е0415Е0415Е, reason: contains not printable characters */
        private List<String> f1234b041504150415;

        /* JADX INFO: renamed from: b0415ЕЕ04150415Е, reason: contains not printable characters */
        private VelocityTracker f1235b041504150415;

        /* JADX INFO: renamed from: b0415ЕЕЕ0415Е, reason: contains not printable characters */
        private final String f1237b04150415;

        /* JADX INFO: renamed from: bЕ04150415Е0415Е, reason: contains not printable characters */
        private List<String> f1239b041504150415;

        /* JADX INFO: renamed from: bЕ0415ЕЕ0415Е, reason: contains not printable characters */
        private final String f1241b04150415;

        /* JADX INFO: renamed from: bЕЕ0415Е0415Е, reason: contains not printable characters */
        private List<String> f1243b04150415;

        /* JADX INFO: renamed from: bЕЕЕ04150415Е, reason: contains not printable characters */
        public DecimalFormat f1244b04150415;

        /* JADX INFO: renamed from: b041504150415ЕЕЕ, reason: contains not printable characters */
        private Window.Callback f1230b041504150415 = null;

        /* JADX INFO: renamed from: bЕЕЕ0415ЕЕ, reason: contains not printable characters */
        private Window f1245b0415 = null;

        /* JADX INFO: renamed from: b0415ЕЕ0415ЕЕ, reason: contains not printable characters */
        private AtomicLong f1236b04150415 = new AtomicLong(0);

        /* JADX INFO: renamed from: bЕ0415Е0415ЕЕ, reason: contains not printable characters */
        private AtomicBoolean f1240b04150415 = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b04150415Е0415ЕЕ, reason: contains not printable characters */
        private AtomicBoolean f1231b041504150415 = new AtomicBoolean(false);

        /* JADX INFO: renamed from: bЕЕ04150415ЕЕ, reason: contains not printable characters */
        private AtomicBoolean f1242b04150415 = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b0415Е04150415ЕЕ, reason: contains not printable characters */
        private AtomicInteger f1233b041504150415 = new AtomicInteger(60000);

        /* JADX INFO: renamed from: bЕ041504150415ЕЕ, reason: contains not printable characters */
        private AtomicInteger f1238b041504150415 = new AtomicInteger(500);

        /* JADX INFO: renamed from: b0415041504150415ЕЕ, reason: contains not printable characters */
        private AtomicInteger f1229b0415041504150415 = new AtomicInteger(65535);

        /* JADX INFO: renamed from: bЕЕЕЕ0415Е, reason: contains not printable characters */
        private long f1246b0415 = 0;

        static {
            String str = f1221b0415041504150415;
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("{˨GJIXˣˢˡ@CBQ˜", (char) 178, (char) 5);
            Class cls = Character.TYPE;
            try {
                try {
                    f1221b0415041504150415 = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, str, (char) 29, (char) 3);
                    if (((m6113b04130413() + f1228b0415) * m6113b04130413()) % f1220b04150415041504150415 != f1224b0415041504150415) {
                        f1223b0415041504150415 = m6113b04130413();
                        f1224b0415041504150415 = 17;
                    }
                    f1225b04150415 = kkmkkk.m6355b041D041D041D(dddggd.class);
                    int i = f1223b0415041504150415;
                    if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != m6109b0413041304130413()) {
                        f1223b0415041504150415 = m6113b04130413();
                        f1224b0415041504150415 = m6113b04130413();
                    }
                    f1226b041504150415 = 6;
                    try {
                        f1222b0415041504150415 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("j͖698G͑͐͏/21@͊", Typography.cent, 'T', (char) 2), String.class, cls, cls).invoke(null, "\\", Character.valueOf(SafeJsonPrimitive.NULL_CHAR), (char) 2);
                        f1227b041504150415 = 4096;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }

        public dddggd() throws Throwable {
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("1Ơ|\u007f~\u000eƛƚƙuxw\u0007Ɣ", (char) 228, (char) 3);
            Class cls = Character.TYPE;
            try {
                this.f1237b04150415 = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u007f\u0011|", 'K', (char) 3);
                try {
                    this.f1241b04150415 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("JҳҲ\u0015\u0018\u0017&ҭҬ\u000f\u0012\u0011 ҧ", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 188, (char) 1), String.class, cls, cls, cls).invoke(null, "\u001d'\u001a", 'v', 'N', (char) 2);
                    try {
                        this.f1232b041504150415 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(" ̌knm|̇̆̅dgfù", Typography.copyright, (char) 151, (char) 2), String.class, cls, cls).invoke(null, "\u001e(\u001f", Character.valueOf(Typography.greater), (char) 4);
                        this.f1243b04150415 = new ArrayList();
                        this.f1234b041504150415 = new ArrayList();
                        this.f1239b041504150415 = new ArrayList();
                        try {
                            this.f1244b04150415 = new DecimalFormat((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("XӃӄ)./@Ӊӊ/45Fӏ", '\'', (char) 4), String.class, cls, cls, cls).invoke(null, "63'&%$#\"", (char) 141, (char) 234, (char) 2));
                            this.f1235b041504150415 = null;
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        }

        /* JADX INFO: renamed from: b0413041304130413ГГ0413, reason: contains not printable characters */
        public static int m6103b04130413041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: b041304130413Г0413Г0413, reason: contains not printable characters */
        private long m6104b04130413041304130413(long j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = f1223b0415041504150415;
            if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = 72;
                f1224b0415041504150415 = m6113b04130413();
            }
            return jCurrentTimeMillis - (SystemClock.uptimeMillis() - j);
        }

        /* JADX INFO: renamed from: b04130413Г04130413Г0413, reason: contains not printable characters */
        private String m6105b04130413041304130413(kkxkxx.kkkxxx kkkxxxVar, String str, List<String> list) throws Throwable {
            int i = f1223b0415041504150415;
            if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != m6109b0413041304130413()) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 48;
            }
            Context context = kkkxxxVar.f1802b041B041B041B;
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u000bͶVYXgͱͰͯORQ`ͪ", 'k', (char) 5);
            Class cls = Character.TYPE;
            try {
                try {
                    return xxxxkk.xxxxxk.m7076b041E041E041E((SharedPreferences) Context.class.getMethod(wjjjjj.m6266b043704370437("~}\u000em\u0004}\u0010\u0004\u0004p\u0014\b\n\n\u0018\f\u0016\f\u000f\u001e", '2', (char) 4), String.class, Integer.TYPE).invoke(context, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u0006\u0018\u000b\u0011\u0004", (char) 219, (char) 2), 0), str, "") + TextUtils.join(f1222b0415041504150415, list);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }

        /* JADX INFO: renamed from: b04130413ГГ0413Г0413, reason: contains not printable characters */
        private void m6106b0413041304130413(kkxkxx.kkkxxx kkkxxxVar) throws Throwable {
            this.f1234b041504150415.clear();
            this.f1243b04150415.clear();
            List<String> list = this.f1239b041504150415;
            int i = f1223b0415041504150415;
            if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 28;
            }
            list.clear();
            Context context = kkkxxxVar.f1802b041B041B041B;
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("Mʺʹ\u0018\u001b\u001a)ʴʳ\u0012\u0015\u0014#ʮ", (char) 201, (char) 5);
            Class cls = Character.TYPE;
            try {
                try {
                    SharedPreferences.Editor editorM7065b041E041E041E041E = xxxxkk.xxxxxk.m7065b041E041E041E041E((SharedPreferences) Context.class.getMethod(wjjjjj.m6267b043704370437("\u0010\u000f\u001f~\u0015\u000f!\u0015\u0015\u0002%\u0019\u001b\u001b)\u001d'\u001d /", (char) 15, (char) 152, (char) 3), String.class, Integer.TYPE).invoke(context, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "u\n~\u0007{", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_LT), '9', (char) 0), 0));
                    if (editorM7065b041E041E041E041E != null) {
                        try {
                            xxxxkk.xxxxxk.m7066b041E041E041E041E041E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0016ЀϿ`cbqϺϹZ]\\kϴ", Matrix.MATRIX_TYPE_RANDOM_LT, (char) 2), String.class, cls, cls, cls).invoke(null, "z\u000e{", (char) 217, 'B', (char) 0), "", editorM7065b041E041E041E041E);
                            try {
                                xxxxkk.xxxxxk.m7066b041E041E041E041E041E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("eё5:;Lіїј<ABSѝ", (char) 3, (char) 0), String.class, cls, cls).invoke(null, "JTG", '\b', (char) 3), "", editorM7065b041E041E041E041E);
                                try {
                                    xxxxkk.xxxxxk.m7066b041E041E041E041E041E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Qμλ\u001c\u001f\u001e-ζε\u0016\u0019\u0018'ΰ", 'H', (char) 5), String.class, cls, cls, cls).invoke(null, "r|s", Character.valueOf(Typography.plusMinus), (char) 220, (char) 3), "", editorM7065b041E041E041E041E);
                                    editorM7065b041E041E041E041E.apply();
                                    boolean zInterrupted = Thread.interrupted();
                                    int i2 = f1223b0415041504150415;
                                    if (((f1228b0415 + i2) * i2) % f1220b04150415041504150415 != f1224b0415041504150415) {
                                        f1223b0415041504150415 = 74;
                                        f1224b0415041504150415 = m6113b04130413();
                                    }
                                    if (zInterrupted) {
                                        throw new InterruptedException();
                                    }
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    }
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        }

        /* JADX INFO: renamed from: b0413ГГ04130413Г0413, reason: contains not printable characters */
        private void m6107b0413041304130413(MotionEvent motionEvent, int i) {
            int i2 = f1223b0415041504150415;
            int i3 = f1228b0415;
            int i4 = (i2 + i3) * i2;
            if ((i2 * (i3 + i2)) % m6103b04130413041304130413() != 0) {
                f1223b0415041504150415 = 52;
                f1224b0415041504150415 = 52;
            }
            if (i4 % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = m6113b04130413();
            }
            VelocityTracker velocityTracker = this.f1235b041504150415;
            if (velocityTracker == null) {
                this.f1235b041504150415 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.f1235b041504150415.addMovement(motionEvent);
        }

        /* JADX INFO: renamed from: b0413ГГГ0413Г0413, reason: contains not printable characters */
        public static int m6108b041304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: bГ041304130413ГГ0413, reason: contains not printable characters */
        public static int m6109b0413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: bГ04130413Г0413Г0413, reason: contains not printable characters */
        private void m6110b0413041304130413(kkxkxx.kkkxxx kkkxxxVar, SharedPreferences sharedPreferences, SharedPreferences.Editor editor, String str, List<String> list) {
            StringBuilder sb = new StringBuilder(xxxxkk.xxxxxk.m7076b041E041E041E(sharedPreferences, str, ""));
            int i = this.f1229b0415041504150415.get();
            if (sb.length() >= i) {
                return;
            }
            int i2 = f1223b0415041504150415;
            if ((i2 * (f1228b0415 + i2)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 29;
            }
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (sb.length() >= i) {
                    int i4 = f1223b0415041504150415;
                    if ((i4 * (f1228b0415 + i4)) % f1220b04150415041504150415 == 0) {
                        break;
                    }
                    f1223b0415041504150415 = m6113b04130413();
                    f1224b0415041504150415 = m6113b04130413();
                    break;
                }
                sb.append(list.get(i3) + f1222b0415041504150415);
            }
            list.clear();
            xxxxkk.xxxxxk.m7066b041E041E041E041E041E(str, sb.toString(), editor);
        }

        /* JADX INFO: renamed from: bГ0413Г04130413Г0413, reason: contains not printable characters */
        private void m6111b0413041304130413(MotionEvent motionEvent, int i) throws Exception {
            VelocityTracker velocityTracker = this.f1235b041504150415;
            if (velocityTracker == null) {
                return;
            }
            velocityTracker.addMovement(motionEvent);
            long jM6104b04130413041304130413 = m6104b04130413041304130413(motionEvent.getEventTime());
            if (m6112b041304130413(jM6104b04130413041304130413)) {
                long j = this.f1238b041504150415.get();
                if (j > 0) {
                    long j2 = jM6104b04130413041304130413 - this.f1246b0415;
                    if (((m6113b04130413() + f1228b0415) * m6113b04130413()) % f1220b04150415041504150415 != f1224b0415041504150415) {
                        f1223b0415041504150415 = m6113b04130413();
                        f1224b0415041504150415 = 68;
                    }
                    if (j2 > j) {
                        this.f1235b041504150415.computeCurrentVelocity(1000);
                        float xVelocity = this.f1235b041504150415.getXVelocity(i);
                        float yVelocity = this.f1235b041504150415.getYVelocity(i);
                        Locale locale = Locale.US;
                        String strM6267b043704370437 = wjjjjj.m6267b043704370437("9Ңҡ\u0004\u0007\u0006\u0015Ҝқ}\u0001\u007f\u000fҖ", 'a', Typography.middleDot, (char) 1);
                        Class cls = Character.TYPE;
                        try {
                            String str = (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "e&|h)\u007fk,\u0003n>\u0006qA\ttD\fwG", 'w', (char) 199, (char) 3);
                            Long lValueOf = Long.valueOf(jM6104b04130413041304130413);
                            Integer numValueOf = Integer.valueOf(i);
                            Integer numValueOf2 = Integer.valueOf(motionEvent.getActionMasked());
                            String str2 = this.f1244b04150415.format(motionEvent.getRawX());
                            String str3 = this.f1244b04150415.format(motionEvent.getRawY());
                            int i2 = f1223b0415041504150415;
                            if ((i2 * (f1228b0415 + i2)) % f1220b04150415041504150415 != 0) {
                                f1223b0415041504150415 = 34;
                                f1224b0415041504150415 = 88;
                            }
                            m6114b04130413(this.f1234b041504150415, String.format(locale, str, lValueOf, numValueOf, numValueOf2, str2, str3, this.f1244b04150415.format(xVelocity), this.f1244b04150415.format(yVelocity)));
                            this.f1246b0415 = jM6104b04130413041304130413;
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        } catch (Exception e2) {
                            throw e2;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: bГГГ04130413Г0413, reason: contains not printable characters */
        private boolean m6112b041304130413(long j) {
            AtomicLong atomicLong = this.f1236b04150415;
            int i = f1223b0415041504150415;
            if ((i * (f1228b0415 + i)) % m6103b04130413041304130413() != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 4;
            }
            long j2 = atomicLong.get();
            if (j2 == 0) {
                this.f1236b04150415.set(j);
                return true;
            }
            if (j - j2 > this.f1233b041504150415.get()) {
                return false;
            }
            int i2 = f1223b0415041504150415;
            if ((i2 * (f1228b0415 + i2)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = 43;
                f1224b0415041504150415 = 75;
            }
            return true;
        }

        /* JADX INFO: renamed from: bГГГГ0413Г0413, reason: contains not printable characters */
        public static int m6113b04130413() {
            return 82;
        }

        /* JADX INFO: renamed from: bГГГГГ04130413, reason: contains not printable characters */
        private void m6114b04130413(List<String> list, String str) {
            synchronized (this) {
                try {
                    if (list.size() < f1227b041504150415) {
                        list.add(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b04130413041304130413Г0413, reason: contains not printable characters */
        public void m6115b041304130413041304130413(long j) {
            boolean z;
            this.f1240b04150415.set((kxxkkk.f2044b04330433 & j) != 0);
            AtomicBoolean atomicBoolean = this.f1231b041504150415;
            if ((kxxkkk.f2062b04330433 & j) != 0) {
                int i = f1223b0415041504150415;
                int i2 = f1228b0415;
                int i3 = (i + i2) * i;
                int i4 = f1220b04150415041504150415;
                if (i3 % i4 != f1224b0415041504150415) {
                    f1223b0415041504150415 = 92;
                    f1224b0415041504150415 = 97;
                    if (((i2 + 92) * 92) % i4 != 97) {
                        f1223b0415041504150415 = 33;
                        f1224b0415041504150415 = 11;
                    }
                }
                z = true;
            } else {
                z = false;
            }
            atomicBoolean.set(z);
            this.f1242b04150415.set((j & kxxkkk.f2036b043304330433) != 0);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX INFO: renamed from: b0413Г041304130413Г0413, reason: contains not printable characters */
        public void m6116b04130413041304130413(long j, int i, int i2, int i3, int i4) throws Throwable {
            StringBuilder sb;
            Object objInvoke;
            m6115b041304130413041304130413(j);
            if (i > 0) {
                AtomicInteger atomicInteger = this.f1233b041504150415;
                int i5 = f1223b0415041504150415;
                if ((i5 * (f1228b0415 + i5)) % m6103b04130413041304130413() != 0) {
                    f1223b0415041504150415 = m6113b04130413();
                    f1224b0415041504150415 = m6113b04130413();
                }
                atomicInteger.set(i * 1000);
            }
            if (i2 > 0) {
                this.f1238b041504150415.set(i2);
            }
            if (i3 >= 0) {
                int i6 = f1223b0415041504150415;
                if ((i6 * (f1228b0415 + i6)) % f1220b04150415041504150415 != 0) {
                    f1223b0415041504150415 = 45;
                    f1224b0415041504150415 = 84;
                }
                if (i3 > f1226b041504150415) {
                    i3 = f1226b041504150415;
                }
            } else {
                i3 = f1226b041504150415;
            }
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("P̼\u001c\u001f\u001e-̷̶̵\u0015\u0018\u0017&̰", (char) 136, (char) 5);
            Class cls = Character.TYPE;
            try {
                String string = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u0015", (char) 245, (char) 4);
                for (int i7 = 0; i7 < i3; i7++) {
                    if (i7 == 0) {
                        sb = new StringBuilder();
                        sb.append(string);
                        try {
                            objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("rϝ>A@OϘϗϖ7:9Hϑ", (char) 227, 't', (char) 1), String.class, cls, cls).invoke(null, "oe", (char) 192, (char) 0);
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } else {
                        sb = new StringBuilder();
                        sb.append(string);
                        try {
                            objInvoke = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("&Аqts\u0003ЋЊЉjml{Є", (char) 30, (char) 5), String.class, cls, cls).invoke(null, XHTMLText.Q, (char) 228, (char) 3);
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                    sb.append((String) objInvoke);
                    string = sb.toString();
                }
                this.f1244b04150415 = new DecimalFormat(string);
                if (i4 > 0) {
                    this.f1229b0415041504150415.set(i4);
                }
                this.f1236b04150415.set(0L);
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }

        /* JADX INFO: renamed from: b0413Г0413Г0413Г0413, reason: contains not printable characters */
        public void m6117b0413041304130413(kkxkxx.kkkxxx kkkxxxVar) {
            synchronized (this) {
                try {
                    Context context = kkkxxxVar.f1802b041B041B041B;
                    String strM6266b043704370437 = wjjjjj.m6266b043704370437("BЬ\u000e\u0011\u0010\u001fЧЦХ\u0007\n\t\u0018Р", SafeJsonPrimitive.NULL_CHAR, (char) 2);
                    Class cls = Character.TYPE;
                    try {
                        try {
                            SharedPreferences sharedPreferences = (SharedPreferences) Context.class.getMethod(wjjjjj.m6266b043704370437("#\"2\u0012(\"4((\u00158,..<0:03B", AbstractJsonLexerKt.END_LIST, (char) 1), String.class, Integer.TYPE).invoke(context, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "&8+1$", (char) 30, (char) 5), 0);
                            SharedPreferences.Editor editorM7065b041E041E041E041E = xxxxkk.xxxxxk.m7065b041E041E041E041E(sharedPreferences);
                            if (editorM7065b041E041E041E041E != null) {
                                try {
                                    m6110b0413041304130413(kkkxxxVar, sharedPreferences, editorM7065b041E041E041E041E, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("+ؓz\u007f\u0001\u0012ؘؙؚ\u0002\u0007\b\u0019؟", (char) 151, (char) 4), String.class, cls, cls).invoke(null, "PaM", (char) 136, (char) 5), this.f1243b04150415);
                                    try {
                                        m6110b0413041304130413(kkkxxxVar, sharedPreferences, editorM7065b041E041E041E041E, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Fخد\u0017\u001c\u001d.شص\u001d\"#4غ", Typography.nbsp, (char) 4), String.class, cls, cls, cls).invoke(null, "r|o", (char) 227, 't', (char) 1), this.f1234b041504150415);
                                        try {
                                            m6110b0413041304130413(kkkxxxVar, sharedPreferences, editorM7065b041E041E041E041E, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437(";ʨʧ\u0006\t\b\u0017ʢʡ\u007f\u0003\u0002\u0011ʜ", (char) 210, (char) 5), String.class, cls, cls, cls).invoke(null, "@JA", 'c', (char) 133, (char) 0), this.f1239b041504150415);
                                            editorM7065b041E041E041E041E.apply();
                                        } catch (InvocationTargetException e) {
                                            throw e.getCause();
                                        }
                                    } catch (InvocationTargetException e2) {
                                        throw e2.getCause();
                                    }
                                } catch (InvocationTargetException e3) {
                                    throw e3.getCause();
                                }
                            }
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: bГ0413041304130413Г0413, reason: contains not printable characters */
        public boolean m6118b04130413041304130413(Window window, Window.Callback callback) {
            if (window == null || callback == null) {
                return false;
            }
            if (this.f1230b041504150415 != null && this.f1245b0415 == window) {
                return false;
            }
            if (((f1223b0415041504150415 + m6108b041304130413()) * f1223b0415041504150415) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = 33;
                f1224b0415041504150415 = m6113b04130413();
            }
            if (this == callback) {
                return false;
            }
            this.f1230b041504150415 = callback;
            this.f1245b0415 = window;
            window.setCallback(this);
            int i = f1223b0415041504150415;
            if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 89;
            }
            return true;
        }

        /* JADX INFO: renamed from: bГ0413ГГ0413Г0413, reason: contains not printable characters */
        public Map<String, String> m6119b041304130413(Map<String, String> map) {
            int i;
            int length;
            int size = map.size();
            if (size > 0) {
                i = this.f1229b0415041504150415.get() / size;
                if (i == 0) {
                    map.clear();
                }
            } else {
                i = 0;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String value = entry.getValue();
                if (value != null && value.length() > i) {
                    int iLastIndexOf = value.lastIndexOf(f1222b0415041504150415, i - 1);
                    value = iLastIndexOf >= 0 ? value.substring(0, iLastIndexOf + 1) : "";
                    entry.setValue(value);
                    int i2 = f1223b0415041504150415;
                    if (((f1228b0415 + i2) * i2) % f1220b04150415041504150415 != f1224b0415041504150415) {
                        f1223b0415041504150415 = 85;
                        f1224b0415041504150415 = 13;
                    }
                }
                size--;
                if (size > 0) {
                    if (value == null) {
                        int i3 = f1223b0415041504150415;
                        if (((f1228b0415 + i3) * i3) % f1220b04150415041504150415 != f1224b0415041504150415) {
                            f1223b0415041504150415 = 76;
                            f1224b0415041504150415 = 5;
                        }
                        length = 0;
                    } else {
                        length = value.length();
                    }
                    i += (i - length) / size;
                }
            }
            return map;
        }

        /* JADX INFO: renamed from: bГГ041304130413Г0413, reason: contains not printable characters */
        public void m6120b0413041304130413(Window window) {
            if (window == null || window != this.f1245b0415) {
                return;
            }
            int i = f1223b0415041504150415;
            int i2 = f1228b0415;
            int i3 = f1220b04150415041504150415;
            int i4 = ((i + i2) * i) % i3;
            if ((i * (i2 + i)) % i3 != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = m6113b04130413();
            }
            if (i4 != 0) {
                f1223b0415041504150415 = 0;
                f1224b0415041504150415 = m6113b04130413();
            }
            Window.Callback callback = this.f1230b041504150415;
            if (callback != null) {
                window.setCallback(callback);
                this.f1230b041504150415 = null;
                this.f1245b0415 = null;
            }
        }

        /* JADX INFO: renamed from: bГГ0413Г0413Г0413, reason: contains not printable characters */
        public Map<String, String> m6121b041304130413(kkxkxx.kkkxxx kkkxxxVar) throws InterruptedException {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            synchronized (this) {
                String strM6267b043704370437 = wjjjjj.m6267b043704370437("@ЬЭ\u0011\u0016\u0017(вг\u0017\u001c\u001d.и", 'c', (char) 133, (char) 0);
                Class cls = Character.TYPE;
                try {
                    try {
                        String strM6105b04130413041304130413 = m6105b04130413041304130413(kkkxxxVar, (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "JRG", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), (char) 188, (char) 1), this.f1239b041504150415);
                        if (!mkmmkm.m6774b042F042F042F(strM6105b04130413041304130413)) {
                            try {
                                linkedHashMap.put((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("uѡѢFKL]ѧѨLQRcѭ", Matrix.MATRIX_TYPE_RANDOM_LT, '9', (char) 0), String.class, cls, cls, cls).invoke(null, " (\u001d", Character.valueOf(Typography.copyright), (char) 151, (char) 2), strM6105b04130413041304130413);
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        }
                        try {
                            String strM6105b04130413041304130414 = m6105b04130413041304130413(kkkxxxVar, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0006ͱQTSbͬͫͪJML[ͥ", (char) 219, (char) 2), String.class, cls, cls).invoke(null, "XkY", '\'', (char) 4), this.f1243b04150415);
                            if (!mkmmkm.m6774b042F042F042F(strM6105b04130413041304130414)) {
                                try {
                                    linkedHashMap.put((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("rכBGHYנסעINO`ק", Typography.plusMinus, (char) 220, (char) 3), String.class, cls, cls).invoke(null, "\u0005\u0018\u0006", '\"', (char) 0), strM6105b04130413041304130414);
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
                            }
                            try {
                                String strM6105b04130413041304130415 = m6105b04130413041304130413(kkkxxxVar, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("zӥJOPaӪӫӬQVWhӱ", (char) 217, 'B', (char) 0), String.class, cls, cls).invoke(null, "0<1", (char) 195, (char) 4), this.f1234b041504150415);
                                if (!mkmmkm.m6774b042F042F042F(strM6105b04130413041304130415)) {
                                    try {
                                        linkedHashMap.put((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Jдг\u0015\u0018\u0017&ЮЭ\u000f\u0012\u0011 Ш", '\b', (char) 3), String.class, cls, cls, cls).invoke(null, "9C6", 'a', Character.valueOf(Typography.middleDot), (char) 1), strM6105b04130413041304130415);
                                    } catch (InvocationTargetException e3) {
                                        throw e3.getCause();
                                    }
                                }
                                m6106b0413041304130413(kkkxxxVar);
                            } catch (InvocationTargetException e4) {
                                throw e4.getCause();
                            }
                        } catch (InvocationTargetException e5) {
                            throw e5.getCause();
                        }
                    } catch (InvocationTargetException e6) {
                        throw e6.getCause();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return m6119b041304130413(linkedHashMap);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
            int i = 0;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    f1223b0415041504150415 = m6113b04130413();
                    Window.Callback callback = this.f1230b041504150415;
                    if (((m6113b04130413() + f1228b0415) * m6113b04130413()) % f1220b04150415041504150415 != f1224b0415041504150415) {
                        f1223b0415041504150415 = m6113b04130413();
                        f1224b0415041504150415 = m6113b04130413();
                    }
                    return callback.dispatchGenericMotionEvent(motionEvent);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) throws Exception {
            long jM6104b04130413041304130413 = m6104b04130413041304130413(keyEvent.getEventTime());
            if (this.f1242b04150415.get() && m6112b041304130413(jM6104b04130413041304130413)) {
                Locale locale = Locale.US;
                int i = f1223b0415041504150415;
                if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                    f1223b0415041504150415 = m6113b04130413();
                    f1224b0415041504150415 = m6113b04130413();
                    int i2 = f1223b0415041504150415;
                    if ((i2 * (f1228b0415 + i2)) % f1220b04150415041504150415 != 0) {
                        f1223b0415041504150415 = m6113b04130413();
                        f1224b0415041504150415 = m6113b04130413();
                    }
                }
                String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u0005ѰѱUZ[lѶѷ[`arѼ", '\"', (char) 0);
                Class cls = Character.TYPE;
                try {
                    m6114b04130413(this.f1239b041504150415, String.format(locale, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "`!wc$zf'}i*", 'T', (char) 25, (char) 0), Long.valueOf(jM6104b04130413041304130413), Integer.valueOf(keyEvent.getAction()), Integer.valueOf(keyEvent.getKeyCode()), Integer.valueOf(keyEvent.getRepeatCount())));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            }
            return this.f1230b041504150415.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                    int i = f1223b0415041504150415;
                    if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                        f1223b0415041504150415 = 36;
                        f1224b0415041504150415 = m6113b04130413();
                    }
                } catch (Exception unused) {
                    f1223b0415041504150415 = 86;
                    return this.f1230b041504150415.dispatchKeyShortcutEvent(keyEvent);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            int i = f1223b0415041504150415;
            int i2 = f1228b0415;
            int i3 = f1220b04150415041504150415;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f1224b0415041504150415;
            if ((i * (i2 + i)) % i3 != 0) {
                f1223b0415041504150415 = 43;
                f1224b0415041504150415 = 61;
            }
            if (i4 != i5) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = m6113b04130413();
            }
            return this.f1230b041504150415.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) throws Exception {
            int actionIndex = motionEvent.getActionIndex();
            int actionMasked = motionEvent.getActionMasked();
            int pointerId = motionEvent.getPointerId(actionIndex);
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (actionMasked != 2 && actionMasked != 3) {
                if (actionMasked == 0 && this.f1231b041504150415.get()) {
                    m6107b0413041304130413(motionEvent, pointerId);
                }
                long jM6104b04130413041304130413 = m6104b04130413041304130413(motionEvent.getEventTime());
                if (this.f1240b04150415.get() && m6112b041304130413(jM6104b04130413041304130413)) {
                    Locale locale = Locale.US;
                    String strM6266b043704370437 = wjjjjj.m6266b043704370437("0ڗژ\u0001\u0006\u0007\u0018ڝڞ\u0007\f\r\u001eڣ", (char) 195, (char) 4);
                    Class cls = Character.TYPE;
                    try {
                        String str = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u001d]4 `7#c:&u=)x@,{C/~", (char) 199, '/', (char) 3);
                        Long lValueOf = Long.valueOf(jM6104b04130413041304130413);
                        Integer numValueOf = Integer.valueOf(pointerId);
                        Integer numValueOf2 = Integer.valueOf(actionMasked);
                        DecimalFormat decimalFormat = this.f1244b04150415;
                        int i = f1223b0415041504150415;
                        if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                            f1223b0415041504150415 = m6113b04130413();
                            f1224b0415041504150415 = m6113b04130413();
                        }
                        m6114b04130413(this.f1243b04150415, String.format(locale, str, lValueOf, numValueOf, numValueOf2, decimalFormat.format(motionEvent.getRawX()), this.f1244b04150415.format(motionEvent.getRawY()), this.f1244b04150415.format(motionEvent.getPressure(iFindPointerIndex)), this.f1244b04150415.format(motionEvent.getSize(iFindPointerIndex))));
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
            } else if (actionMasked == 2) {
                boolean z = this.f1231b041504150415.get();
                int i2 = f1223b0415041504150415;
                if ((i2 * (m6108b041304130413() + i2)) % m6103b04130413041304130413() != 0) {
                    f1223b0415041504150415 = 28;
                    f1224b0415041504150415 = 76;
                }
                if (z) {
                    m6111b0413041304130413(motionEvent, pointerId);
                }
            }
            return this.f1230b041504150415.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
            int i = f1223b0415041504150415;
            if ((i * (f1228b0415 + i)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = m6113b04130413();
            }
            try {
                throw null;
            } catch (Exception unused) {
                f1223b0415041504150415 = 53;
                return this.f1230b041504150415.dispatchTrackballEvent(motionEvent);
            }
        }

        @Override // android.view.Window.Callback
        public void onActionModeFinished(ActionMode actionMode) {
            int i = f1223b0415041504150415;
            if ((i * (f1228b0415 + i)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = 42;
                f1224b0415041504150415 = m6113b04130413();
            }
            this.f1230b041504150415.onActionModeFinished(actionMode);
        }

        @Override // android.view.Window.Callback
        public void onActionModeStarted(ActionMode actionMode) {
            int i = 0;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    int i2 = f1223b0415041504150415;
                    if ((i2 * (f1228b0415 + i2)) % f1220b04150415041504150415 != 0) {
                        f1223b0415041504150415 = 43;
                        f1224b0415041504150415 = 33;
                    }
                    f1223b0415041504150415 = 3;
                    this.f1230b041504150415.onActionModeStarted(actionMode);
                    return;
                }
            }
        }

        @Override // android.view.Window.Callback
        public void onAttachedToWindow() {
            int i = 2;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    f1223b0415041504150415 = 27;
                    this.f1230b041504150415.onAttachedToWindow();
                    int iM6113b04130413 = m6113b04130413();
                    if ((iM6113b04130413 * (m6108b041304130413() + iM6113b04130413)) % f1220b04150415041504150415 != 0) {
                        f1223b0415041504150415 = 2;
                        f1224b0415041504150415 = 35;
                        return;
                    }
                    return;
                }
            }
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            Window.Callback callback = this.f1230b041504150415;
            int i = f1223b0415041504150415;
            if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = 17;
                f1224b0415041504150415 = m6113b04130413();
                int i2 = f1223b0415041504150415;
                if ((i2 * (m6108b041304130413() + i2)) % f1220b04150415041504150415 != 0) {
                    f1223b0415041504150415 = m6113b04130413();
                    f1224b0415041504150415 = 83;
                }
            }
            callback.onContentChanged();
        }

        @Override // android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            int i2 = f1223b0415041504150415;
            if ((i2 * (f1228b0415 + i2)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 79;
            }
            if (((m6113b04130413() + f1228b0415) * m6113b04130413()) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = 12;
                f1224b0415041504150415 = m6113b04130413();
            }
            return this.f1230b041504150415.onCreatePanelMenu(i, menu);
        }

        @Override // android.view.Window.Callback
        public View onCreatePanelView(int i) {
            int i2 = f1223b0415041504150415;
            if ((i2 * (f1228b0415 + i2)) % m6103b04130413041304130413() != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = m6113b04130413();
            }
            return this.f1230b041504150415.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public void onDetachedFromWindow() {
            this.f1230b041504150415.onDetachedFromWindow();
            int i = 2;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    f1223b0415041504150415 = 83;
                    return;
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean onMenuItemSelected(int i, MenuItem menuItem) {
            int i2 = f1223b0415041504150415;
            if (((f1228b0415 + i2) * i2) % m6103b04130413041304130413() != f1224b0415041504150415) {
                f1223b0415041504150415 = 55;
                f1224b0415041504150415 = 46;
            }
            return this.f1230b041504150415.onMenuItemSelected(i, menuItem);
        }

        @Override // android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            Window.Callback callback = this.f1230b041504150415;
            int i2 = f1223b0415041504150415;
            int i3 = ((f1228b0415 + i2) * i2) % f1220b04150415041504150415;
            int iM6109b0413041304130413 = m6109b0413041304130413();
            int i4 = f1223b0415041504150415;
            if (((f1228b0415 + i4) * i4) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = 65;
                f1224b0415041504150415 = m6113b04130413();
            }
            if (i3 != iM6109b0413041304130413) {
                f1223b0415041504150415 = 19;
                f1224b0415041504150415 = 47;
            }
            return callback.onMenuOpened(i, menu);
        }

        @Override // android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            Window.Callback callback = this.f1230b041504150415;
            int i2 = f1223b0415041504150415;
            int iM6108b041304130413 = i2 * (m6108b041304130413() + i2);
            int i3 = f1220b04150415041504150415;
            if (iM6108b041304130413 % i3 != 0) {
                f1223b0415041504150415 = 79;
                f1224b0415041504150415 = 67;
                if ((79 * (f1228b0415 + 79)) % i3 != 0) {
                    f1223b0415041504150415 = m6113b04130413();
                    f1224b0415041504150415 = 56;
                }
            }
            callback.onPanelClosed(i, menu);
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            Window.Callback callback = this.f1230b041504150415;
            int i2 = f1223b0415041504150415;
            if ((i2 * (f1228b0415 + i2)) % m6103b04130413041304130413() != 0) {
                f1223b0415041504150415 = 22;
                f1224b0415041504150415 = 60;
            }
            int i3 = f1223b0415041504150415;
            if (((f1228b0415 + i3) * i3) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 14;
            }
            return callback.onPreparePanel(i, view, menu);
        }

        @Override // android.view.Window.Callback
        public boolean onSearchRequested() {
            int i = f1223b0415041504150415;
            if ((i * (f1228b0415 + i)) % m6103b04130413041304130413() != 0) {
                f1223b0415041504150415 = 44;
                f1224b0415041504150415 = 66;
            }
            Window.Callback callback = this.f1230b041504150415;
            int i2 = f1223b0415041504150415;
            if (((f1228b0415 + i2) * i2) % m6103b04130413041304130413() != f1224b0415041504150415) {
                f1223b0415041504150415 = 16;
                f1224b0415041504150415 = 36;
            }
            return callback.onSearchRequested();
        }

        @Override // android.view.Window.Callback
        public boolean onSearchRequested(SearchEvent searchEvent) {
            int i = f1223b0415041504150415;
            if ((i * (m6108b041304130413() + i)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = m6113b04130413();
            }
            boolean zOnSearchRequested = this.f1230b041504150415.onSearchRequested();
            int i2 = f1223b0415041504150415;
            if ((i2 * (f1228b0415 + i2)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = 30;
                f1224b0415041504150415 = m6113b04130413();
            }
            return zOnSearchRequested;
        }

        @Override // android.view.Window.Callback
        public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
            Window.Callback callback = this.f1230b041504150415;
            int i = f1223b0415041504150415;
            int i2 = f1228b0415;
            int i3 = f1220b04150415041504150415;
            if (((i + i2) * i) % i3 != 0) {
                if (((i2 + i) * i) % i3 != f1224b0415041504150415) {
                    f1223b0415041504150415 = m6113b04130413();
                    f1224b0415041504150415 = m6113b04130413();
                }
                f1223b0415041504150415 = 32;
                f1224b0415041504150415 = m6113b04130413();
            }
            callback.onWindowAttributesChanged(layoutParams);
        }

        @Override // android.view.Window.Callback
        public void onWindowFocusChanged(boolean z) {
            this.f1230b041504150415.onWindowFocusChanged(z);
            int i = f1223b0415041504150415;
            if ((i * (f1228b0415 + i)) % f1220b04150415041504150415 != 0) {
                f1223b0415041504150415 = m6113b04130413();
                f1224b0415041504150415 = 13;
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            int i = f1223b0415041504150415;
            if (((f1228b0415 + i) * i) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = 65;
                f1224b0415041504150415 = 2;
            }
            return this.f1230b041504150415.onWindowStartingActionMode(callback);
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            Window.Callback callback2 = this.f1230b041504150415;
            int i2 = f1223b0415041504150415;
            if (((f1228b0415 + i2) * i2) % f1220b04150415041504150415 != f1224b0415041504150415) {
                f1223b0415041504150415 = 41;
                f1224b0415041504150415 = m6113b04130413();
            }
            return callback2.onWindowStartingActionMode(callback);
        }
    }

    public static final class gddggd implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b04150415ЕЕЕЕ, reason: contains not printable characters */
        public static int f1247b04150415 = 1;

        /* JADX INFO: renamed from: b0415Е0415ЕЕЕ, reason: contains not printable characters */
        public static int f1248b04150415 = 0;

        /* JADX INFO: renamed from: bЕ0415ЕЕЕЕ, reason: contains not printable characters */
        public static int f1249b0415 = 40;

        /* JADX INFO: renamed from: bЕЕ0415ЕЕЕ, reason: contains not printable characters */
        public static int f1250b0415 = 2;

        /* JADX INFO: renamed from: b0415ЕЕЕЕЕ, reason: contains not printable characters */
        private kkxkxx.kkkxxx f1251b0415;

        /* JADX INFO: renamed from: b041304130413ГГГ0413, reason: contains not printable characters */
        public static int m6122b0413041304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: b04130413Г0413ГГ0413, reason: contains not printable characters */
        private void m6123b0413041304130413(Activity activity) {
            Window window;
            int i = f1249b0415;
            if (((f1247b04150415 + i) * i) % f1250b0415 != f1248b04150415) {
                int iM6126b041304130413 = m6126b041304130413();
                f1249b0415 = iM6126b041304130413;
                f1248b04150415 = 92;
                if (((f1247b04150415 + iM6126b041304130413) * iM6126b041304130413) % f1250b0415 != 92) {
                    f1249b0415 = m6126b041304130413();
                    f1248b04150415 = 42;
                }
            }
            if (activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            dgdggd.m6099b041304130413().m6118b04130413041304130413(window, window.getCallback());
        }

        /* JADX INFO: renamed from: b0413Г04130413ГГ0413, reason: contains not printable characters */
        private void m6124b0413041304130413(Activity activity) {
            if (activity == null) {
                return;
            }
            int i = 5;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    f1249b0415 = 90;
                    while (true) {
                        try {
                            int[] iArr = new int[-1];
                            int i2 = f1249b0415;
                            if (((f1247b04150415 + i2) * i2) % f1250b0415 != f1248b04150415) {
                                f1249b0415 = m6126b041304130413();
                                f1248b04150415 = 37;
                            }
                        } catch (Exception unused2) {
                            f1249b0415 = m6126b041304130413();
                            Window window = activity.getWindow();
                            if (window != null) {
                                dgdggd.m6099b041304130413().m6120b0413041304130413(window);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b0413ГГ0413ГГ0413, reason: contains not printable characters */
        public static int m6125b041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: bГ0413Г0413ГГ0413, reason: contains not printable characters */
        public static int m6126b041304130413() {
            return 14;
        }

        /* JADX INFO: renamed from: bГГГ0413ГГ0413, reason: contains not printable characters */
        public static int m6127b04130413() {
            return 0;
        }

        /* JADX INFO: renamed from: bГГ04130413ГГ0413, reason: contains not printable characters */
        public void m6128b041304130413(kkxkxx.kkkxxx kkkxxxVar) {
            int i = 4;
            while (true) {
                try {
                    i /= 0;
                    int i2 = f1249b0415;
                    if ((i2 * (f1247b04150415 + i2)) % m6125b041304130413() != 0) {
                        f1249b0415 = 59;
                        f1248b04150415 = m6126b041304130413();
                    }
                } catch (Exception unused) {
                    f1249b0415 = 54;
                    this.f1251b0415 = kkkxxxVar;
                    return;
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            m6124b0413041304130413(activity);
            int i = 4;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    f1249b0415 = 11;
                    try {
                        throw null;
                    } catch (Exception unused2) {
                        f1249b0415 = m6126b041304130413();
                        return;
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            int i = f1249b0415;
            if (((f1247b04150415 + i) * i) % m6125b041304130413() != f1248b04150415) {
                f1249b0415 = m6126b041304130413();
                f1248b04150415 = 92;
            }
            m6123b0413041304130413(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i = f1249b0415;
            if ((i * (f1247b04150415 + i)) % f1250b0415 != 0) {
                f1249b0415 = m6126b041304130413();
                f1248b04150415 = 91;
            }
            dddggd dddggdVarM6099b041304130413 = dgdggd.m6099b041304130413();
            kkxkxx.kkkxxx kkkxxxVar = this.f1251b0415;
            int i2 = f1249b0415;
            if (((f1247b04150415 + i2) * i2) % f1250b0415 != f1248b04150415) {
                f1249b0415 = 58;
                f1248b04150415 = 99;
            }
            dddggdVarM6099b041304130413.m6117b0413041304130413(kkkxxxVar);
        }
    }

    /* JADX INFO: renamed from: b041304130413ГГ04130413, reason: contains not printable characters */
    public static final void m6096b04130413041304130413(long j, int i, int i2, int i3, int i4) throws Throwable {
        dddggd dddggdVar = f1216b0427042704270427;
        int iM6101b041304130413 = (m6101b041304130413() + m6097b0413041304130413()) * m6101b041304130413();
        int i5 = f1219b0427042704270427;
        if (iM6101b041304130413 % i5 != f1214b04270427042704270427) {
            int i6 = f1215b04270427042704270427;
            if ((i6 * (f1217b04270427042704270427 + i6)) % i5 != 0) {
                f1215b04270427042704270427 = 68;
                f1214b04270427042704270427 = 32;
            }
            f1214b04270427042704270427 = m6101b041304130413();
        }
        dddggdVar.m6116b04130413041304130413(j, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: b04130413ГГГ04130413, reason: contains not printable characters */
    public static int m6097b0413041304130413() {
        return 1;
    }

    /* JADX INFO: renamed from: b0413Г0413ГГ04130413, reason: contains not printable characters */
    public static final Map<String, String> m6098b0413041304130413(kkxkxx.kkkxxx kkkxxxVar) throws InterruptedException {
        return f1216b0427042704270427.m6121b041304130413(kkkxxxVar);
    }

    /* JADX INFO: renamed from: b0413ГГГГ04130413, reason: contains not printable characters */
    public static /* synthetic */ dddggd m6099b041304130413() {
        dddggd dddggdVar = f1216b0427042704270427;
        int i = f1215b04270427042704270427;
        if (((f1217b04270427042704270427 + i) * i) % f1219b0427042704270427 != f1214b04270427042704270427) {
            int iM6101b041304130413 = m6101b041304130413();
            if ((iM6101b041304130413 * (f1217b04270427042704270427 + iM6101b041304130413)) % f1219b0427042704270427 != 0) {
                f1215b04270427042704270427 = m6101b041304130413();
                f1214b04270427042704270427 = 91;
            }
            f1215b04270427042704270427 = m6101b041304130413();
            f1214b04270427042704270427 = 99;
        }
        return dddggdVar;
    }

    /* JADX INFO: renamed from: bГ04130413ГГ04130413, reason: contains not printable characters */
    public static final void m6100b0413041304130413(kkxkxx.kkkxxx kkkxxxVar, long j) {
        Context context = kkkxxxVar.f1802b041B041B041B;
        if (context instanceof Application) {
            Application application = (Application) context;
            gddggd gddggdVar = f1218b0427042704270427;
            int i = f1215b04270427042704270427;
            if (((f1217b04270427042704270427 + i) * i) % f1219b0427042704270427 != m6102b041304130413()) {
                int i2 = f1215b04270427042704270427;
                if (((f1217b04270427042704270427 + i2) * i2) % f1219b0427042704270427 != f1214b04270427042704270427) {
                    f1215b04270427042704270427 = 30;
                    f1214b04270427042704270427 = m6101b041304130413();
                }
                f1215b04270427042704270427 = m6101b041304130413();
                f1214b04270427042704270427 = 16;
            }
            application.registerActivityLifecycleCallbacks(gddggdVar);
            gddggdVar.m6128b041304130413(kkkxxxVar);
            f1216b0427042704270427.m6115b041304130413041304130413(j);
        }
    }

    /* JADX INFO: renamed from: bГ0413ГГГ04130413, reason: contains not printable characters */
    public static int m6101b041304130413() {
        return 90;
    }

    /* JADX INFO: renamed from: bГГ0413ГГ04130413, reason: contains not printable characters */
    public static int m6102b041304130413() {
        return 0;
    }
}
