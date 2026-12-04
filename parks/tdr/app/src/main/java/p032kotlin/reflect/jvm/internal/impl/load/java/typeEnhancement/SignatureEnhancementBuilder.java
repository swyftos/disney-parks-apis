package p032kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import Ka.l;
import Pa.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.IndexedValue;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import p032kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import p079za.G;
import p079za.q;
import p079za.w;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
final class SignatureEnhancementBuilder {
    private final Map<String, PredefinedFunctionEnhancementInfo> signatures = new LinkedHashMap();

    public final Map<String, PredefinedFunctionEnhancementInfo> build() {
        return this.signatures;
    }

    /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
    public final class ClassEnhancementBuilder {
        private final String className;
        final /* synthetic */ SignatureEnhancementBuilder this$0;

        public ClassEnhancementBuilder(SignatureEnhancementBuilder signatureEnhancementBuilder, String className) {
            C1346t.f(className, "className");
            this.this$0 = signatureEnhancementBuilder;
            this.className = className;
        }

        public static /* synthetic */ void function$default(ClassEnhancementBuilder classEnhancementBuilder, String str, String str2, l lVar, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            classEnhancementBuilder.function(str, str2, lVar);
        }

        public final void function(String name, String str, l<? super FunctionEnhancementBuilder, G> block) {
            C1346t.f(name, "name");
            C1346t.f(block, "block");
            Map map = this.this$0.signatures;
            FunctionEnhancementBuilder functionEnhancementBuilder = new FunctionEnhancementBuilder(this, name, str);
            block.invoke(functionEnhancementBuilder);
            q<String, PredefinedFunctionEnhancementInfo> qVarBuild = functionEnhancementBuilder.build();
            map.put(qVarBuild.c(), qVarBuild.d());
        }

        public final String getClassName() {
            return this.className;
        }

        /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
        public final class FunctionEnhancementBuilder {
            private final String errorsSinceLanguageVersion;
            private final String functionName;
            private final List<q<String, TypeEnhancementInfo>> parameters;
            private q<String, TypeEnhancementInfo> returnType;
            final /* synthetic */ ClassEnhancementBuilder this$0;

            public FunctionEnhancementBuilder(ClassEnhancementBuilder classEnhancementBuilder, String functionName, String str) {
                C1346t.f(functionName, "functionName");
                this.this$0 = classEnhancementBuilder;
                this.functionName = functionName;
                this.errorsSinceLanguageVersion = str;
                this.parameters = new ArrayList();
                this.returnType = w.a("V", null);
            }

            public final q<String, PredefinedFunctionEnhancementInfo> build() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
                String className = this.this$0.getClassName();
                String str = this.functionName;
                List<q<String, TypeEnhancementInfo>> list = this.parameters;
                ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((q) it.next()).c());
                }
                String strSignature = signatureBuildingComponents.signature(className, signatureBuildingComponents.jvmDescriptor(str, arrayList, this.returnType.c()));
                TypeEnhancementInfo typeEnhancementInfoD = this.returnType.d();
                List<q<String, TypeEnhancementInfo>> list2 = this.parameters;
                ArrayList arrayList2 = new ArrayList(C1321q.v(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((TypeEnhancementInfo) ((q) it2.next()).d());
                }
                return w.a(strSignature, new PredefinedFunctionEnhancementInfo(typeEnhancementInfoD, arrayList2, this.errorsSinceLanguageVersion));
            }

            public final void parameter(String type, JavaTypeQualifiers... qualifiers) {
                TypeEnhancementInfo typeEnhancementInfo;
                C1346t.f(type, "type");
                C1346t.f(qualifiers, "qualifiers");
                List<q<String, TypeEnhancementInfo>> list = this.parameters;
                if (qualifiers.length == 0) {
                    typeEnhancementInfo = null;
                } else {
                    Iterable<IndexedValue> iterableY0 = C1314j.y0(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(f.c(M.d(C1321q.v(iterableY0, 10)), 16));
                    for (IndexedValue indexedValue : iterableY0) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.c()), (JavaTypeQualifiers) indexedValue.d());
                    }
                    typeEnhancementInfo = new TypeEnhancementInfo(linkedHashMap);
                }
                list.add(w.a(type, typeEnhancementInfo));
            }

            public final void returns(String type, JavaTypeQualifiers... qualifiers) {
                C1346t.f(type, "type");
                C1346t.f(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableY0 = C1314j.y0(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(f.c(M.d(C1321q.v(iterableY0, 10)), 16));
                for (IndexedValue indexedValue : iterableY0) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.c()), (JavaTypeQualifiers) indexedValue.d());
                }
                this.returnType = w.a(type, new TypeEnhancementInfo(linkedHashMap));
            }

            public final void returns(JvmPrimitiveType type) {
                C1346t.f(type, "type");
                String desc = type.getDesc();
                C1346t.e(desc, "getDesc(...)");
                this.returnType = w.a(desc, null);
            }
        }
    }
}
