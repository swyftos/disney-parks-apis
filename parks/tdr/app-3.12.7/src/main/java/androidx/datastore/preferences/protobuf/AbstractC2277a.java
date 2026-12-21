package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC2277a;
import androidx.datastore.preferences.protobuf.AbstractC2277a.AbstractC0209a;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2277a<MessageType extends AbstractC2277a<MessageType, BuilderType>, BuilderType extends AbstractC0209a<MessageType, BuilderType>> implements P {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0209a<MessageType extends AbstractC2277a<MessageType, BuilderType>, BuilderType extends AbstractC0209a<MessageType, BuilderType>> implements P.a {
        protected static <T> void e(Iterable<T> iterable, List<? super T> list) {
            C2300y.a(iterable);
            if (!(iterable instanceof C)) {
                if (iterable instanceof Z) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    f(iterable, list);
                    return;
                }
            }
            List<?> underlyingElements = ((C) iterable).getUnderlyingElements();
            C c10 = (C) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (c10.size() - size) + " is null.";
                    for (int size2 = c10.size() - 1; size2 >= size; size2--) {
                        c10.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC2283g) {
                    c10.G((AbstractC2283g) obj);
                } else if (obj instanceof byte[]) {
                    c10.G(AbstractC2283g.i((byte[]) obj));
                } else {
                    c10.add((String) obj);
                }
            }
        }

        private static <T> void f(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t10 : iterable) {
                if (t10 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t10);
            }
        }

        protected static UninitializedMessageException l(P p10) {
            return new UninitializedMessageException(p10);
        }

        protected abstract BuilderType g(MessageType messagetype);

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType a(P p10) {
            if (getDefaultInstanceForType().getClass().isInstance(p10)) {
                return (BuilderType) g((AbstractC2277a) p10);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    protected static <T> void c(Iterable<T> iterable, List<? super T> list) {
        AbstractC0209a.e(iterable, list);
    }

    private String g(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public AbstractC2283g b() {
        try {
            AbstractC2283g.h hVarT = AbstractC2283g.t(getSerializedSize());
            d(hVarT.b());
            return hVarT.a();
        } catch (IOException e10) {
            throw new RuntimeException(g("ByteString"), e10);
        }
    }

    int e() {
        throw new UnsupportedOperationException();
    }

    int f(f0 f0Var) {
        int iE = e();
        if (iE != -1) {
            return iE;
        }
        int iE2 = f0Var.e(this);
        i(iE2);
        return iE2;
    }

    UninitializedMessageException h() {
        return new UninitializedMessageException(this);
    }

    void i(int i10) {
        throw new UnsupportedOperationException();
    }

    public void j(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamE0 = CodedOutputStream.e0(outputStream, CodedOutputStream.I(getSerializedSize()));
        d(codedOutputStreamE0);
        codedOutputStreamE0.b0();
    }
}
