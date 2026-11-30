package androidx.media3.exoplayer;

import android.media.MediaFormat;
import android.os.Bundle;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public static final b b = new C0015b().a();
    private final Map<String, Object> a;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.b$b, reason: collision with other inner class name */
    public static final class C0015b {
        private final Map<String, Object> a;

        public b a() {
            return new b(this.a);
        }

        public C0015b b(String str) {
            this.a.remove(str);
            return this;
        }

        public C0015b c(String str, ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                this.a.put(str, null);
                return this;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            byteBufferAllocate.put(byteBuffer.duplicate());
            byteBufferAllocate.flip();
            this.a.put(str, byteBufferAllocate);
            return this;
        }

        public C0015b d(String str, float f) {
            this.a.put(str, Float.valueOf(f));
            return this;
        }

        public C0015b e(String str, int i) {
            this.a.put(str, Integer.valueOf(i));
            return this;
        }

        public C0015b f(String str, long j) {
            this.a.put(str, Long.valueOf(j));
            return this;
        }

        public C0015b g(String str, String str2) {
            this.a.put(str, str2);
            return this;
        }

        public C0015b() {
            this.a = new HashMap();
        }

        private C0015b(b bVar) {
            this.a = new HashMap(bVar.a);
        }
    }

    public static C0015b d(MediaFormat mediaFormat, Set<String> set) {
        C0015b c0015b = new C0015b();
        for (String str : set) {
            if (mediaFormat.containsKey(str)) {
                int valueTypeForKey = mediaFormat.getValueTypeForKey(str);
                if (valueTypeForKey == 1) {
                    c0015b.e(str, mediaFormat.getInteger(str));
                } else if (valueTypeForKey == 2) {
                    c0015b.f(str, mediaFormat.getLong(str));
                } else if (valueTypeForKey == 3) {
                    c0015b.d(str, mediaFormat.getFloat(str));
                } else if (valueTypeForKey == 4) {
                    c0015b.g(str, mediaFormat.getString(str));
                } else if (valueTypeForKey == 5) {
                    c0015b.c(str, mediaFormat.getByteBuffer(str));
                }
            }
        }
        return c0015b;
    }

    public void b(MediaFormat mediaFormat) {
        for (Map.Entry<String, Object> entry : this.a.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                mediaFormat.setString(key, null);
            } else if (value instanceof Integer) {
                mediaFormat.setInteger(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                mediaFormat.setLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                mediaFormat.setFloat(key, ((Float) value).floatValue());
            } else if (value instanceof String) {
                mediaFormat.setString(key, (String) value);
            } else if (value instanceof ByteBuffer) {
                mediaFormat.setByteBuffer(key, (ByteBuffer) value);
            }
        }
    }

    public C0015b c() {
        return new C0015b();
    }

    public Set<String> e() {
        return this.a.keySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.a.equals(((b) obj).a);
        }
        return false;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, Object> entry : this.a.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof Integer) {
                    bundle.putInt(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    bundle.putLong(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    bundle.putFloat(key, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    bundle.putString(key, (String) value);
                } else if (value instanceof ByteBuffer) {
                    ByteBuffer byteBuffer = (ByteBuffer) value;
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.duplicate().get(bArr);
                    bundle.putByteArray(key, bArr);
                }
            }
        }
        return bundle;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    private b(Map<String, Object> map) {
        this.a = Collections.unmodifiableMap(map);
    }
}
