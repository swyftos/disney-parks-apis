package com.snap.camerakit.internal;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a23 extends va0 {
    public final ds2 a;
    public final ArrayList b;

    public a23(ds2 ds2Var, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ds2Var.getClass();
        this.a = ds2Var;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (ps.a >= 9) {
            arrayList.add(xn.a(i, i2));
        }
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        Date dateB;
        if (yx4Var.q() == u16.NULL) {
            yx4Var.J0();
            return null;
        }
        String strB = yx4Var.b();
        synchronized (this.b) {
            try {
                Iterator it = this.b.iterator();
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
        return this.a.a(dateB);
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        Date date = (Date) obj;
        if (date == null) {
            jd0Var.W();
            return;
        }
        synchronized (this.b) {
            jd0Var.H(((DateFormat) this.b.get(0)).format(date));
        }
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
