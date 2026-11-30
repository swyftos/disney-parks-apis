package com.snap.camerakit.internal;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes31.dex */
public final class h25 extends va0 {
    public static final es4 b = new es4();
    public final ArrayList a;

    public h25() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (ps.a >= 9) {
            arrayList.add(xn.a(2, 2));
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        Date dateB;
        if (yx4Var.q() == u16.NULL) {
            yx4Var.N0();
            return null;
        }
        String strB = yx4Var.b();
        synchronized (this) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    try {
                        dateB = ((DateFormat) it.next()).parse(strB);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    dateB = e65.b(strB, new ParsePosition(0));
                } catch (ParseException e) {
                    throw new sr5(strB, e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dateB;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        Date date = (Date) obj;
        synchronized (this) {
            try {
                if (date == null) {
                    jd0Var.X();
                } else {
                    jd0Var.H(((DateFormat) this.a.get(0)).format(date));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
