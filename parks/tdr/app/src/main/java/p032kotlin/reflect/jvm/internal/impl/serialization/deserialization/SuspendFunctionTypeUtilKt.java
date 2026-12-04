package p032kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import p032kotlin.reflect.jvm.internal.impl.name.CallableId;
import p032kotlin.reflect.jvm.internal.impl.name.FqName;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: suspendFunctionTypeUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class SuspendFunctionTypeUtilKt {
    public static final FqName KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME = new FqName("kotlin.suspend");
    public static final CallableId KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME_CALLABLE_ID;

    static {
        FqName fqName = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier = Name.identifier("suspend");
        C1346t.e(nameIdentifier, "identifier(...)");
        KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME_CALLABLE_ID = new CallableId(fqName, nameIdentifier);
    }
}
