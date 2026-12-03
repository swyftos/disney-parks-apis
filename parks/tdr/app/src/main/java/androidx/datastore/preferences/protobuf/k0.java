package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: TextFormatEscaper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class k0 {

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0810g f8829a;

        a(AbstractC0810g abstractC0810g) {
            this.f8829a = abstractC0810g;
        }

        @Override // androidx.datastore.preferences.protobuf.k0.b
        public byte a(int i5) {
            return this.f8829a.d(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.k0.b
        public int size() {
            return this.f8829a.size();
        }
    }

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    private interface b {
        byte a(int i5);

        int size();
    }

    static String a(AbstractC0810g abstractC0810g) {
        return b(new a(abstractC0810g));
    }

    static String b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i5 = 0; i5 < bVar.size(); i5++) {
            byte bA = bVar.a(i5);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    static String c(String str) {
        return a(AbstractC0810g.k(str));
    }
}
