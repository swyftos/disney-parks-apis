package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class p2 {

    class a implements c {
        final /* synthetic */ j a;

        a(j jVar) {
            this.a = jVar;
        }

        @Override // com.google.protobuf.p2.c
        public byte a(int i) {
            return this.a.f(i);
        }

        @Override // com.google.protobuf.p2.c
        public int size() {
            return this.a.size();
        }
    }

    class b implements c {
        final /* synthetic */ byte[] a;

        b(byte[] bArr) {
            this.a = bArr;
        }

        @Override // com.google.protobuf.p2.c
        public byte a(int i) {
            return this.a[i];
        }

        @Override // com.google.protobuf.p2.c
        public int size() {
            return this.a.length;
        }
    }

    private interface c {
        byte a(int i);

        int size();
    }

    static String a(j jVar) {
        return b(new a(jVar));
    }

    static String b(c cVar) {
        StringBuilder sb = new StringBuilder(cVar.size());
        for (int i = 0; i < cVar.size(); i++) {
            byte bA = cVar.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case TYPE_MESSAGE_VALUE:
                        sb.append("\\v");
                        break;
                    case TYPE_BYTES_VALUE:
                        sb.append("\\f");
                        break;
                    case TYPE_UINT32_VALUE:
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

    static String c(byte[] bArr) {
        return b(new b(bArr));
    }

    static String d(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    static String e(String str) {
        return a(j.q(str));
    }
}
