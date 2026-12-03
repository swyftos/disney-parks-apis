package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0804a;
import androidx.datastore.preferences.protobuf.AbstractC0804a.AbstractC0093a;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0804a<MessageType extends AbstractC0804a<MessageType, BuilderType>, BuilderType extends AbstractC0093a<MessageType, BuilderType>> implements P {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0093a<MessageType extends AbstractC0804a<MessageType, BuilderType>, BuilderType extends AbstractC0093a<MessageType, BuilderType>> implements P.a {
        protected static <T> void e(Iterable<T> iterable, List<? super T> list) {
            C0827y.a(iterable);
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
            C c5 = (C) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (c5.size() - size) + " is null.";
                    for (int size2 = c5.size() - 1; size2 >= size; size2--) {
                        c5.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC0810g) {
                    c5.I((AbstractC0810g) obj);
                } else if (obj instanceof byte[]) {
                    c5.I(AbstractC0810g.i((byte[]) obj));
                } else {
                    c5.add((String) obj);
                }
            }
        }

        private static <T> void f(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t5 : iterable) {
                if (t5 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t5);
            }
        }

        protected static UninitializedMessageException l(P p5) {
            return new UninitializedMessageException(p5);
        }

        protected abstract BuilderType g(MessageType messagetype);

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType a(P p5) {
            if (getDefaultInstanceForType().getClass().isInstance(p5)) {
                return (BuilderType) g((AbstractC0804a) p5);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    protected static <T> void c(Iterable<T> iterable, List<? super T> list) {
        AbstractC0093a.e(iterable, list);
    }

    private String g(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public AbstractC0810g b() {
        try {
            AbstractC0810g.h hVarT = AbstractC0810g.t(getSerializedSize());
            d(hVarT.b());
            return hVarT.a();
        } catch (IOException e5) {
            throw new RuntimeException(g("ByteString"), e5);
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

    void i(int i5) {
        throw new UnsupportedOperationException();
    }

    public void j(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamE0 = CodedOutputStream.e0(outputStream, CodedOutputStream.I(getSerializedSize()));
        d(codedOutputStreamE0);
        codedOutputStreamE0.b0();
    }
}
