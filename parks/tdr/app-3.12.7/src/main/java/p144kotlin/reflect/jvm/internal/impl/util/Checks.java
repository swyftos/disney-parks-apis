package p144kotlin.reflect.jvm.internal.impl.util;

import Ka.l;
import Ua.p;
import java.util.Arrays;
import java.util.Collection;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import p144kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class Checks {
    private final l<FunctionDescriptor, String> additionalCheck;
    private final Check[] checks;
    private final Name name;
    private final Collection<Name> nameList;
    private final p regex;

    /* JADX WARN: Multi-variable type inference failed */
    private Checks(Name name, p pVar, Collection<Name> collection, l<? super FunctionDescriptor, String> lVar, Check... checkArr) {
        this.name = name;
        this.regex = pVar;
        this.nameList = collection;
        this.additionalCheck = lVar;
        this.checks = checkArr;
    }

    public final CheckResult checkAll(FunctionDescriptor functionDescriptor) {
        C4448t.f(functionDescriptor, "functionDescriptor");
        for (Check check : this.checks) {
            String strInvoke = check.invoke(functionDescriptor);
            if (strInvoke != null) {
                return new CheckResult.IllegalSignature(strInvoke);
            }
        }
        String strInvoke2 = this.additionalCheck.invoke(functionDescriptor);
        return strInvoke2 != null ? new CheckResult.IllegalSignature(strInvoke2) : CheckResult.SuccessCheck.INSTANCE;
    }

    public final boolean isApplicable(FunctionDescriptor functionDescriptor) {
        C4448t.f(functionDescriptor, "functionDescriptor");
        if (this.name != null && !C4448t.a(functionDescriptor.getName(), this.name)) {
            return false;
        }
        if (this.regex != null) {
            String strAsString = functionDescriptor.getName().asString();
            C4448t.e(strAsString, "asString(...)");
            if (!this.regex.i(strAsString)) {
                return false;
            }
        }
        Collection<Name> collection = this.nameList;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ Checks(Name name, Check[] checkArr, l lVar, int i10, C4440k c4440k) {
        this(name, checkArr, (l<? super FunctionDescriptor, String>) ((i10 & 4) != 0 ? new l() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.2
            @Override // Ka.l
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                C4448t.f(functionDescriptor, "<this>");
                return null;
            }
        } : lVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Name name, Check[] checks, l<? super FunctionDescriptor, String> additionalChecks) {
        this(name, (p) null, (Collection<Name>) null, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        C4448t.f(name, "name");
        C4448t.f(checks, "checks");
        C4448t.f(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(p pVar, Check[] checkArr, l lVar, int i10, C4440k c4440k) {
        this(pVar, checkArr, (l<? super FunctionDescriptor, String>) ((i10 & 4) != 0 ? new l() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.3
            @Override // Ka.l
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                C4448t.f(functionDescriptor, "<this>");
                return null;
            }
        } : lVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(p regex, Check[] checks, l<? super FunctionDescriptor, String> additionalChecks) {
        this((Name) null, regex, (Collection<Name>) null, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        C4448t.f(regex, "regex");
        C4448t.f(checks, "checks");
        C4448t.f(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Collection collection, Check[] checkArr, l lVar, int i10, C4440k c4440k) {
        this((Collection<Name>) collection, checkArr, (l<? super FunctionDescriptor, String>) ((i10 & 4) != 0 ? new l() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.4
            @Override // Ka.l
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                C4448t.f(functionDescriptor, "<this>");
                return null;
            }
        } : lVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Collection<Name> nameList, Check[] checks, l<? super FunctionDescriptor, String> additionalChecks) {
        this((Name) null, (p) null, nameList, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        C4448t.f(nameList, "nameList");
        C4448t.f(checks, "checks");
        C4448t.f(additionalChecks, "additionalChecks");
    }
}
