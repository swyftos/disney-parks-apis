package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4NativePeer;
import com.couchbase.lite.internal.fleece.impl.NativeFLEncoder;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class FLEncoder extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeFLEncoder();
    protected final Map<String, Object> arguments;
    protected final NativeImpl impl;

    public static final class JSONEncoder extends ManagedFLEncoder {
        @Override // com.couchbase.lite.internal.fleece.FLEncoder.ManagedFLEncoder, com.couchbase.lite.internal.fleece.FLEncoder, java.lang.AutoCloseable
        public /* bridge */ /* synthetic */ void close() {
            super.close();
        }

        @Override // com.couchbase.lite.internal.fleece.FLEncoder.ManagedFLEncoder
        public /* bridge */ /* synthetic */ void closePeer(LogDomain logDomain) throws Exception {
            super.closePeer(logDomain);
        }

        @Override // com.couchbase.lite.internal.fleece.FLEncoder
        public byte[] finish() {
            throw new UnsupportedOperationException("finish not supported for JSONEncoders");
        }

        @Override // com.couchbase.lite.internal.fleece.FLEncoder
        public FLSliceResult finish2() {
            throw new UnsupportedOperationException("finish2 not supported for JSONEncoders");
        }

        public String finishJSON() throws LiteCoreException {
            final NativeImpl nativeImpl = this.impl;
            Objects.requireNonNull(nativeImpl);
            return (String) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.y
                @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
                public final Object apply(Object obj) {
                    return nativeImpl.nFinishJSON(((Long) obj).longValue());
                }
            });
        }

        private JSONEncoder(NativeImpl nativeImpl, long j) {
            super(nativeImpl, j);
        }
    }

    static class ManagedFLEncoder extends FLEncoder {
        ManagedFLEncoder(NativeImpl nativeImpl, long j) {
            super(nativeImpl, j);
        }

        public static /* synthetic */ void B(ManagedFLEncoder managedFLEncoder, Long l) {
            NativeImpl nativeImpl = managedFLEncoder.impl;
            if (nativeImpl != null) {
                nativeImpl.nFree(l.longValue());
            }
        }

        @Override // com.couchbase.lite.internal.fleece.FLEncoder, java.lang.AutoCloseable
        public void close() throws Exception {
            closePeer(null);
        }

        public void closePeer(LogDomain logDomain) throws Exception {
            releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.fleece.z
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) {
                    FLEncoder.ManagedFLEncoder.B(this.a, (Long) obj);
                }
            });
        }

        protected void finalize() throws Throwable {
            try {
                closePeer(LogDomain.DATABASE);
            } finally {
                super.finalize();
            }
        }
    }

    public interface NativeImpl {
        boolean nBeginArray(long j, long j2);

        boolean nBeginDict(long j, long j2);

        long nCreateFleeceEncoder();

        long nCreateJSONEncoder();

        boolean nEndArray(long j);

        boolean nEndDict(long j);

        byte[] nFinish(long j) throws LiteCoreException;

        FLSliceResult nFinish2(long j) throws LiteCoreException;

        FLSliceResult nFinish3(long j) throws LiteCoreException;

        String nFinishJSON(long j) throws LiteCoreException;

        void nFree(long j);

        void nReset(long j);

        boolean nWriteBool(long j, boolean z);

        boolean nWriteData(long j, byte[] bArr);

        boolean nWriteDouble(long j, double d);

        boolean nWriteFloat(long j, float f);

        boolean nWriteInt(long j, long j2);

        boolean nWriteKey(long j, String str);

        boolean nWriteNull(long j);

        boolean nWriteString(long j, String str);

        boolean nWriteStringChars(long j, char[] cArr);

        boolean nWriteValue(long j, long j2);
    }

    static final class UnmanagedFLEncoder extends FLEncoder {
        UnmanagedFLEncoder(NativeImpl nativeImpl, long j) {
            super(nativeImpl, j);
        }

        public static /* synthetic */ void B(UnmanagedFLEncoder unmanagedFLEncoder, Long l) {
            synchronized (unmanagedFLEncoder.arguments) {
                unmanagedFLEncoder.arguments.clear();
            }
            unmanagedFLEncoder.impl.nReset(l.longValue());
        }

        @Override // com.couchbase.lite.internal.fleece.FLEncoder, java.lang.AutoCloseable
        public void close() throws Exception {
            releasePeer(null, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.fleece.a0
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) {
                    FLEncoder.UnmanagedFLEncoder.B(this.a, (Long) obj);
                }
            });
        }
    }

    public static byte[] encodeMap(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            try {
                FLEncoder managedEncoder = getManagedEncoder();
                try {
                    managedEncoder.write(map);
                    byte[] bArrFinish = managedEncoder.finish();
                    managedEncoder.close();
                    return bArrFinish;
                } catch (Throwable th) {
                    if (managedEncoder != null) {
                        try {
                            managedEncoder.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (LiteCoreException e) {
                Log.w(LogDomain.REPLICATOR, "Failed encoding map: " + map, e);
            }
        }
        return null;
    }

    public static JSONEncoder getJSONEncoder() {
        NativeImpl nativeImpl = NATIVE_IMPL;
        return new JSONEncoder(nativeImpl, nativeImpl.nCreateJSONEncoder());
    }

    public static FLEncoder getManagedEncoder() {
        NativeImpl nativeImpl = NATIVE_IMPL;
        return new ManagedFLEncoder(nativeImpl, nativeImpl.nCreateFleeceEncoder());
    }

    public static FLEncoder getUnmanagedEncoder(long j) {
        return new UnmanagedFLEncoder(NATIVE_IMPL, j);
    }

    public static /* synthetic */ Boolean y(final FLEncoder fLEncoder, Object obj, final Long l) {
        fLEncoder.getClass();
        if (obj == null) {
            return Boolean.valueOf(fLEncoder.impl.nWriteNull(l.longValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(fLEncoder.impl.nWriteBool(l.longValue(), ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Number) {
            if (obj instanceof Integer) {
                return Boolean.valueOf(fLEncoder.impl.nWriteInt(l.longValue(), ((Integer) obj).longValue()));
            }
            if (obj instanceof Long) {
                return Boolean.valueOf(fLEncoder.impl.nWriteInt(l.longValue(), ((Long) obj).longValue()));
            }
            if (obj instanceof Short) {
                return Boolean.valueOf(fLEncoder.impl.nWriteInt(l.longValue(), ((Short) obj).longValue()));
            }
            return obj instanceof Double ? Boolean.valueOf(fLEncoder.impl.nWriteDouble(l.longValue(), ((Double) obj).doubleValue())) : Boolean.valueOf(fLEncoder.impl.nWriteFloat(l.longValue(), ((Float) obj).floatValue()));
        }
        if (obj instanceof String) {
            return Boolean.valueOf(fLEncoder.impl.nWriteString(l.longValue(), (String) obj));
        }
        if (obj instanceof char[]) {
            return Boolean.valueOf(fLEncoder.writeString((char[]) obj));
        }
        if (obj instanceof byte[]) {
            return Boolean.valueOf(fLEncoder.impl.nWriteData(l.longValue(), (byte[]) obj));
        }
        if (obj instanceof List) {
            return Boolean.valueOf(fLEncoder.write((List<?>) obj));
        }
        if (obj instanceof Map) {
            return Boolean.valueOf(fLEncoder.write((Map<String, Object>) obj));
        }
        boolean z = false;
        if (obj instanceof FLValue) {
            Boolean bool = (Boolean) ((FLValue) obj).withContent(new Fn.NonNullFunction() { // from class: com.couchbase.lite.internal.fleece.v
                @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunction
                public final Object apply(Object obj2) {
                    return Boolean.valueOf(this.a.impl.nWriteValue(l.longValue(), ((Long) obj2).longValue()));
                }
            });
            if (bool != null && bool.booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (obj instanceof FLDict) {
            Boolean bool2 = (Boolean) ((FLDict) obj).withContent(new Fn.Function() { // from class: com.couchbase.lite.internal.fleece.w
                @Override // com.couchbase.lite.internal.utils.Fn.Function
                public final Object apply(Object obj2) {
                    return Boolean.valueOf(this.a.impl.nWriteValue(l.longValue(), ((Long) obj2).longValue()));
                }
            });
            if (bool2 != null && bool2.booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (!(obj instanceof FLArray)) {
            if (!(obj instanceof FLEncodable)) {
                return Boolean.FALSE;
            }
            ((FLEncodable) obj).encodeTo(fLEncoder);
            return Boolean.TRUE;
        }
        Boolean bool3 = (Boolean) ((FLArray) obj).withContent(new Fn.Function() { // from class: com.couchbase.lite.internal.fleece.x
            @Override // com.couchbase.lite.internal.utils.Fn.Function
            public final Object apply(Object obj2) {
                return Boolean.valueOf(this.a.impl.nWriteValue(l.longValue(), ((Long) obj2).longValue()));
            }
        });
        if (bool3 != null && bool3.booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public boolean beginArray(final long j) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.p
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.impl.nBeginArray(((Long) obj).longValue(), j));
            }
        })).booleanValue();
    }

    public boolean beginDict(final long j) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.s
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.impl.nBeginDict(((Long) obj).longValue(), j));
            }
        })).booleanValue();
    }

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public boolean endArray() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.r
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nEndArray(((Long) obj).longValue()));
            }
        })).booleanValue();
    }

    public boolean endDict() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.m
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nEndDict(((Long) obj).longValue()));
            }
        })).booleanValue();
    }

    public byte[] finish() throws LiteCoreException {
        return this.impl.nFinish(getPeer());
    }

    public FLSliceResult finish2() throws LiteCoreException {
        return this.impl.nFinish2(getPeer());
    }

    public FLSliceResult finish3() throws LiteCoreException {
        return this.impl.nFinish3(getPeer());
    }

    public Object getArg(String str) {
        Object obj;
        synchronized (this.arguments) {
            obj = this.arguments.get(str);
        }
        return obj;
    }

    public void reset() {
        this.impl.nReset(getPeer());
    }

    public FLEncoder setArg(String str, Object obj) {
        synchronized (this.arguments) {
            this.arguments.put(str, obj);
        }
        return this;
    }

    @Override // com.couchbase.lite.internal.core.C4NativePeer
    public String toString() {
        StringBuilder sb = new StringBuilder("FLEncoder{");
        sb.append(ClassUtils.objId(this));
        sb.append('/');
        sb.append(super.toString());
        sb.append('[');
        boolean z = true;
        for (Map.Entry<String, Object> entry : this.arguments.entrySet()) {
            if (z) {
                z = false;
            } else {
                sb.append(',');
            }
            sb.append((Object) entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
        }
        sb.append("]}");
        return sb.toString();
    }

    public boolean write(Map<String, Object> map) {
        boolean zBeginDict;
        if (map == null) {
            zBeginDict = beginDict(0L);
        } else {
            boolean zBeginDict2 = beginDict(map.size());
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                zBeginDict2 = zBeginDict2 && writeKey(entry.getKey()) && writeValue(entry.getValue());
            }
            zBeginDict = zBeginDict2;
        }
        return zBeginDict && endDict();
    }

    public boolean writeData(final byte[] bArr) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.u
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.impl.nWriteData(((Long) obj).longValue(), bArr));
            }
        })).booleanValue();
    }

    public boolean writeKey(final String str) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.t
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.impl.nWriteKey(((Long) obj).longValue(), str));
            }
        })).booleanValue();
    }

    public boolean writeNull() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.l
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nWriteNull(((Long) obj).longValue()));
            }
        })).booleanValue();
    }

    public boolean writeString(final String str) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.n
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.impl.nWriteString(((Long) obj).longValue(), str));
            }
        })).booleanValue();
    }

    public boolean writeValue(final Object obj) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.q
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj2) {
                return FLEncoder.y(this.a, obj, (Long) obj2);
            }
        })).booleanValue();
    }

    private FLEncoder(NativeImpl nativeImpl, long j) {
        super(j);
        this.arguments = new HashMap();
        this.impl = nativeImpl;
    }

    public boolean writeString(final char[] cArr) {
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.o
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.impl.nWriteStringChars(((Long) obj).longValue(), cArr));
            }
        })).booleanValue();
    }

    public boolean write(List<?> list) {
        boolean zBeginArray;
        if (list == null) {
            zBeginArray = beginArray(0L);
        } else {
            boolean zBeginArray2 = beginArray(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                zBeginArray2 = zBeginArray2 && writeValue(it.next());
            }
            zBeginArray = zBeginArray2;
        }
        return zBeginArray && endArray();
    }
}
