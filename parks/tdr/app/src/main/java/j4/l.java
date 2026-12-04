package J4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class l extends o {
    final /* synthetic */ m h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l(m mVar, p pVar, CharSequence charSequence) {
        super(pVar, charSequence);
        this.h = mVar;
    }

    @Override // J4.o
    final int c(int i) {
        return i + 1;
    }

    @Override // J4.o
    final int d(int i) {
        CharSequence charSequence = this.c;
        int length = charSequence.length();
        k.a(i, length, "index");
        while (i < length) {
            m mVar = this.h;
            if (mVar.a.a(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
