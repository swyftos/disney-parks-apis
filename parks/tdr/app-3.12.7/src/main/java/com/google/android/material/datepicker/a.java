package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: CalendarConstraints.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0296a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f30885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f30886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f30887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f30888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f30890f;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    class C0296a implements Parcelable.Creator<a> {
        C0296a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a((l) parcel.readParcelable(l.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f30891e = s.a(l.b(1900, 0).f30993f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f30892f = s.a(l.b(2100, 11).f30993f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f30893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f30894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f30895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f30896d;

        b(a aVar) {
            this.f30893a = f30891e;
            this.f30894b = f30892f;
            this.f30896d = f.a(Long.MIN_VALUE);
            this.f30893a = aVar.f30885a.f30993f;
            this.f30894b = aVar.f30886b.f30993f;
            this.f30895c = Long.valueOf(aVar.f30888d.f30993f);
            this.f30896d = aVar.f30887c;
        }

        public a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f30896d);
            l lVarL = l.l(this.f30893a);
            l lVarL2 = l.l(this.f30894b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f30895c;
            return new a(lVarL, lVarL2, cVar, l10 == null ? null : l.l(l10.longValue()), null);
        }

        public b b(long j10) {
            this.f30895c = Long.valueOf(j10);
            return this;
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public interface c extends Parcelable {
        boolean w(long j10);
    }

    /* synthetic */ a(l lVar, l lVar2, c cVar, l lVar3, C0296a c0296a) {
        this(lVar, lVar2, cVar, lVar3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    l e(l lVar) {
        if (lVar.compareTo(this.f30885a) < 0) {
            return this.f30885a;
        }
        return lVar.compareTo(this.f30886b) > 0 ? this.f30886b : lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30885a.equals(aVar.f30885a) && this.f30886b.equals(aVar.f30886b) && p146l0.c.a(this.f30888d, aVar.f30888d) && this.f30887c.equals(aVar.f30887c);
    }

    public c f() {
        return this.f30887c;
    }

    l h() {
        return this.f30886b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f30885a, this.f30886b, this.f30888d, this.f30887c});
    }

    int l() {
        return this.f30890f;
    }

    l m() {
        return this.f30888d;
    }

    l o() {
        return this.f30885a;
    }

    int p() {
        return this.f30889e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f30885a, 0);
        parcel.writeParcelable(this.f30886b, 0);
        parcel.writeParcelable(this.f30888d, 0);
        parcel.writeParcelable(this.f30887c, 0);
    }

    private a(l lVar, l lVar2, c cVar, l lVar3) {
        this.f30885a = lVar;
        this.f30886b = lVar2;
        this.f30888d = lVar3;
        this.f30887c = cVar;
        if (lVar3 != null && lVar.compareTo(lVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (lVar3 != null && lVar3.compareTo(lVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f30890f = lVar.Y(lVar2) + 1;
        this.f30889e = (lVar2.f30990c - lVar.f30990c) + 1;
    }
}
