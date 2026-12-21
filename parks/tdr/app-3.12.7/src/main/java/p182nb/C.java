package p182nb;

import java.lang.annotation.Annotation;
import p104hb.h;
import p104hb.j;
import p130jb.d;
import p130jb.e;
import p130jb.f;
import p130jb.m;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p157lb.X;
import p170mb.AbstractC4557b;
import p170mb.EnumC4556a;
import p170mb.InterfaceC4560e;

/* JADX INFO: compiled from: Polymorphic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lhb/j;", "serializer", "actualSerializer", "", "classDiscriminator", "Lza/G;", "d", "(Lhb/j;Lhb/j;Ljava/lang/String;)V", "Ljb/m;", "kind", "b", "(Ljb/m;)V", "Ljb/f;", "Lmb/b;", "json", "c", "(Ljb/f;Lmb/b;)Ljava/lang/String;", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C {

    /* JADX INFO: compiled from: Polymorphic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49106a;

        static {
            int[] iArr = new int[EnumC4556a.values().length];
            try {
                iArr[EnumC4556a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4556a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4556a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49106a = iArr;
        }
    }

    public static final void b(m kind) {
        C4448t.f(kind, "kind");
        if (kind instanceof m.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof e) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof d) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String c(f fVar, AbstractC4557b json) {
        C4448t.f(fVar, "<this>");
        C4448t.f(json, "json");
        for (Annotation annotation : fVar.getAnnotations()) {
            if (annotation instanceof InterfaceC4560e) {
                return ((InterfaceC4560e) annotation).discriminator();
            }
        }
        return json.getConfiguration().getClassDiscriminator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(j<?> jVar, j<?> jVar2, String str) {
        if ((jVar instanceof h) && X.a(jVar2.getDescriptor()).contains(str)) {
            String serialName = ((h) jVar).getDescriptor().getSerialName();
            throw new IllegalStateException(("Sealed class '" + jVar2.getDescriptor().getSerialName() + "' cannot be serialized as base class '" + serialName + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}
