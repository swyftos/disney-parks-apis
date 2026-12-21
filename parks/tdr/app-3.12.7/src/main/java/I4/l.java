package I4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class l extends o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ m f2785h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l(m mVar, p pVar, CharSequence charSequence) {
        super(pVar, charSequence);
        this.f2785h = mVar;
    }

    @Override // I4.o
    final int c(int i10) {
        return i10 + 1;
    }

    @Override // I4.o
    final int d(int i10) {
        CharSequence charSequence = this.f2789c;
        int length = charSequence.length();
        k.a(i10, length, "index");
        while (i10 < length) {
            m mVar = this.f2785h;
            if (mVar.f2786a.a(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
