package androidx.datastore.preferences.protobuf;

import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class l1 {

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f7727a;

        a(g gVar) {
            this.f7727a = gVar;
        }

        @Override // androidx.datastore.preferences.protobuf.l1.b
        public byte a(int i6) {
            return this.f7727a.d(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.l1.b
        public int size() {
            return this.f7727a.size();
        }
    }

    private interface b {
        byte a(int i6);

        int size();
    }

    static String a(g gVar) {
        return b(new a(gVar));
    }

    static String b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i6 = 0; i6 < bVar.size(); i6++) {
            byte bA = bVar.a(i6);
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
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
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
        return a(g.i(str));
    }
}
