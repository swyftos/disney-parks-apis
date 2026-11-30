package com.google.crypto.tink.shaded.protobuf;

import com.google.protobuf.Field;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class l1 {

    class a implements b {
        final /* synthetic */ h a;

        a(h hVar) {
            this.a = hVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.l1.b
        public byte a(int i) {
            return this.a.c(i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.l1.b
        public int size() {
            return this.a.size();
        }
    }

    private interface b {
        byte a(int i);

        int size();
    }

    static String a(h hVar) {
        return b(new a(hVar));
    }

    static String b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i = 0; i < bVar.size(); i++) {
            byte bA = bVar.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case Field.PACKED_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                        sb.append("\\t");
                        break;
                    case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                        sb.append("\\n");
                        break;
                    case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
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
        return a(h.h(str));
    }
}
