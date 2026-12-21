package expo.modules.filesystem.next;

import android.content.Context;
import android.net.Uri;
import androidx.tracing.Trace;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.reactnative.ReactMessageView;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.classcomponent.ClassComponentBuilder;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionBuilder;
import expo.modules.kotlin.functions.SuspendFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.PropertyComponentBuilderWithThis;
import expo.modules.kotlin.typedarray.TypedArray;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lexpo/modules/filesystem/next/FileSystemNextModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-file-system_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileSystemNextModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystemNextModule.kt\nexpo/modules/filesystem/next/FileSystemNextModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 AsyncFunctionBuilder.kt\nexpo/modules/kotlin/functions/AsyncFunctionBuilderKt\n+ 6 AsyncFunctionBuilder.kt\nexpo/modules/kotlin/functions/AsyncFunctionBuilder\n+ 7 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 8 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n+ 9 ModuleDefinitionBuilder.kt\nexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder\n+ 10 ClassComponentBuilder.kt\nexpo/modules/kotlin/classcomponent/ClassComponentBuilder\n+ 11 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeKt\n+ 12 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeProvider\n+ 13 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 14 PropertyComponentBuilder.kt\nexpo/modules/kotlin/objects/PropertyComponentBuilderWithThis\n*L\n1#1,213:1\n61#2:214\n14#3:215\n25#3:216\n27#4,3:217\n31#4:1171\n262#5:220\n36#6:221\n39#6,3:251\n181#7,8:222\n168#7:230\n158#7,8:233\n189#7:241\n168#7:242\n158#7,8:243\n167#7,2:259\n158#7,8:263\n171#7,7:275\n168#7:282\n158#7,8:285\n176#7:293\n171#7,7:302\n168#7:309\n158#7,8:312\n176#7:320\n171#7,7:329\n168#7:336\n158#7,8:339\n176#7:347\n181#7,8:356\n168#7:364\n158#7,8:367\n189#7:375\n168#7:376\n158#7,8:377\n187#7:385\n181#7,8:394\n168#7:402\n158#7,8:405\n189#7:413\n168#7:414\n158#7,8:415\n187#7:423\n171#7,7:432\n168#7:439\n158#7,8:442\n176#7:450\n171#7,7:459\n168#7:466\n158#7,8:469\n176#7:477\n171#7,7:486\n168#7:493\n158#7,8:496\n176#7:504\n181#7,8:528\n168#7:536\n158#7,8:539\n189#7:547\n168#7:548\n158#7,8:549\n187#7:557\n181#7,8:566\n168#7:574\n158#7,8:577\n189#7:585\n168#7:586\n158#7,8:587\n187#7:595\n171#7,7:664\n168#7:671\n158#7,8:674\n176#7:682\n167#7,2:697\n158#7,8:701\n171#7,7:713\n168#7:720\n158#7,8:723\n176#7:731\n181#7,8:740\n168#7:748\n158#7,8:751\n189#7:759\n168#7:760\n158#7,8:761\n187#7:769\n181#7,8:778\n168#7:786\n158#7,8:789\n189#7:797\n168#7:798\n158#7,8:799\n187#7:807\n171#7,7:816\n168#7:823\n158#7,8:826\n176#7:834\n167#7,2:859\n158#7,8:863\n167#7,2:902\n158#7,8:906\n171#7,7:918\n168#7:925\n158#7,8:928\n176#7:936\n171#7,7:945\n168#7:952\n158#7,8:955\n176#7:963\n181#7,8:972\n168#7:980\n158#7,8:983\n189#7:991\n168#7:992\n158#7,8:993\n187#7:1001\n171#7,7:1025\n168#7:1032\n158#7,8:1035\n176#7:1043\n181#7,8:1052\n168#7:1060\n158#7,8:1063\n189#7:1071\n168#7:1072\n158#7,8:1073\n187#7:1081\n181#7,8:1090\n168#7:1098\n158#7,8:1101\n189#7:1109\n168#7:1110\n158#7,8:1111\n187#7:1119\n171#7,7:1143\n168#7:1150\n158#7,8:1153\n176#7:1161\n143#8,2:231\n143#8,2:261\n143#8,2:283\n143#8,2:310\n143#8,2:337\n143#8,2:365\n143#8,2:403\n143#8,2:440\n143#8,2:467\n143#8,2:494\n143#8,2:537\n143#8,2:575\n143#8,2:672\n143#8,2:699\n143#8,2:721\n143#8,2:749\n143#8,2:787\n143#8,2:824\n143#8,2:861\n143#8,2:904\n143#8,2:926\n143#8,2:953\n143#8,2:981\n143#8,2:1033\n143#8,2:1061\n143#8,2:1099\n143#8,2:1151\n202#9,5:254\n207#9,3:271\n210#9,2:690\n202#9,5:692\n207#9,3:709\n210#9,2:895\n202#9,5:897\n207#9,3:914\n210#9,2:1169\n96#10:274\n99#10,3:298\n185#10,2:512\n187#10,2:525\n185#10,2:603\n187#10,2:616\n185#10,2:618\n187#10,2:631\n185#10,2:633\n187#10,2:646\n185#10,2:648\n187#10,2:661\n96#10:712\n99#10,3:736\n185#10,2:842\n187#10,2:855\n185#10,2:880\n187#10,2:893\n96#10:917\n99#10,3:941\n185#10,2:1009\n187#10,2:1022\n185#10,2:1127\n187#10,2:1140\n20#11:294\n20#11:321\n20#11:348\n20#11:386\n20#11:424\n20#11:451\n20#11:478\n20#11:505\n20#11:516\n20#11:558\n20#11:596\n20#11:607\n20#11:622\n20#11:637\n20#11:652\n20#11:683\n20#11:732\n20#11:770\n20#11:808\n20#11:835\n20#11:846\n20#11:871\n20#11:884\n20#11:937\n20#11:964\n20#11:1002\n20#11:1013\n20#11:1044\n20#11:1082\n20#11:1120\n20#11:1131\n20#11:1162\n13#12,3:295\n13#12,3:322\n13#12,3:349\n13#12,3:387\n13#12,3:425\n13#12,3:452\n13#12,3:479\n13#12,3:506\n13#12,3:517\n13#12,3:559\n13#12,3:597\n13#12,3:608\n13#12,3:623\n13#12,3:638\n13#12,3:653\n13#12,3:684\n13#12,3:733\n13#12,3:771\n13#12,3:809\n13#12,3:836\n13#12,3:847\n13#12,3:872\n13#12,3:885\n13#12,3:938\n13#12,3:965\n13#12,3:1003\n13#12,3:1014\n13#12,3:1045\n13#12,3:1083\n13#12,3:1121\n13#12,3:1132\n13#12,3:1163\n127#13:301\n130#13,3:325\n127#13:328\n130#13,3:352\n139#13:355\n142#13,3:390\n139#13:393\n142#13,3:428\n127#13:431\n130#13,3:455\n127#13:458\n130#13,3:482\n127#13:485\n130#13,3:509\n139#13:527\n142#13,3:562\n139#13:565\n142#13,3:600\n127#13:663\n130#13,3:687\n139#13:739\n142#13,3:774\n139#13:777\n142#13,3:812\n127#13:815\n130#13,3:839\n127#13:944\n130#13,3:968\n139#13:971\n142#13,3:1006\n127#13:1024\n130#13,3:1048\n139#13:1051\n142#13,3:1086\n139#13:1089\n142#13,3:1124\n127#13:1142\n130#13,3:1166\n42#14,2:514\n46#14,5:520\n42#14,2:605\n46#14,5:611\n42#14,2:620\n46#14,5:626\n42#14,2:635\n46#14,5:641\n42#14,2:650\n46#14,5:656\n42#14,2:844\n46#14,5:850\n55#14,2:857\n59#14,5:875\n42#14,2:882\n46#14,5:888\n42#14,2:1011\n46#14,5:1017\n42#14,2:1129\n46#14,5:1135\n*S KotlinDebug\n*F\n+ 1 FileSystemNextModule.kt\nexpo/modules/filesystem/next/FileSystemNextModule\n*L\n26#1:214\n26#1:215\n26#1:216\n26#1:217,3\n26#1:1171\n35#1:220\n35#1:221\n35#1:251,3\n35#1:222,8\n35#1:230\n35#1:233,8\n35#1:241\n35#1:242\n35#1:243,8\n68#1:259,2\n68#1:263,8\n69#1:275,7\n69#1:282\n69#1:285,8\n69#1:293\n73#1:302,7\n73#1:309\n73#1:312,8\n73#1:320\n76#1:329,7\n76#1:336\n76#1:339,8\n76#1:347\n80#1:356,8\n80#1:364\n80#1:367,8\n80#1:375\n80#1:376\n80#1:377,8\n80#1:385\n84#1:394,8\n84#1:402\n84#1:405,8\n84#1:413\n84#1:414\n84#1:415,8\n84#1:423\n97#1:432,7\n97#1:439\n97#1:442,8\n97#1:450\n101#1:459,7\n101#1:466\n101#1:469,8\n101#1:477\n105#1:486,7\n105#1:493\n105#1:496,8\n105#1:504\n113#1:528,8\n113#1:536\n113#1:539,8\n113#1:547\n113#1:548\n113#1:549,8\n113#1:557\n117#1:566,8\n117#1:574\n117#1:577,8\n117#1:585\n117#1:586\n117#1:587,8\n117#1:595\n145#1:664,7\n145#1:671\n145#1:674,8\n145#1:682\n150#1:697,2\n150#1:701,8\n151#1:713,7\n151#1:720\n151#1:723,8\n151#1:731\n154#1:740,8\n154#1:748\n154#1:751,8\n154#1:759\n154#1:760\n154#1:761,8\n154#1:769\n157#1:778,8\n157#1:786\n157#1:789,8\n157#1:797\n157#1:798\n157#1:799,8\n157#1:807\n160#1:816,7\n160#1:823\n160#1:826,8\n160#1:834\n165#1:859,2\n165#1:863,8\n173#1:902,2\n173#1:906,8\n174#1:918,7\n174#1:925\n174#1:928,8\n174#1:936\n178#1:945,7\n178#1:952\n178#1:955,8\n178#1:963\n182#1:972,8\n182#1:980\n182#1:983,8\n182#1:991\n182#1:992\n182#1:993,8\n182#1:1001\n190#1:1025,7\n190#1:1032\n190#1:1035,8\n190#1:1043\n194#1:1052,8\n194#1:1060\n194#1:1063,8\n194#1:1071\n194#1:1072\n194#1:1073,8\n194#1:1081\n198#1:1090,8\n198#1:1098\n198#1:1101,8\n198#1:1109\n198#1:1110\n198#1:1111,8\n198#1:1119\n207#1:1143,7\n207#1:1150\n207#1:1153,8\n207#1:1161\n35#1:231,2\n68#1:261,2\n69#1:283,2\n73#1:310,2\n76#1:337,2\n80#1:365,2\n84#1:403,2\n97#1:440,2\n101#1:467,2\n105#1:494,2\n113#1:537,2\n117#1:575,2\n145#1:672,2\n150#1:699,2\n151#1:721,2\n154#1:749,2\n157#1:787,2\n160#1:824,2\n165#1:861,2\n173#1:904,2\n174#1:926,2\n178#1:953,2\n182#1:981,2\n190#1:1033,2\n194#1:1061,2\n198#1:1099,2\n207#1:1151,2\n68#1:254,5\n68#1:271,3\n68#1:690,2\n150#1:692,5\n150#1:709,3\n150#1:895,2\n173#1:897,5\n173#1:914,3\n173#1:1169,2\n69#1:274\n69#1:298,3\n109#1:512,2\n109#1:525,2\n121#1:603,2\n121#1:616,2\n125#1:618,2\n125#1:631,2\n133#1:633,2\n133#1:646,2\n141#1:648,2\n141#1:661,2\n151#1:712\n151#1:736,3\n163#1:842,2\n163#1:855,2\n168#1:880,2\n168#1:893,2\n174#1:917\n174#1:941,3\n186#1:1009,2\n186#1:1022,2\n202#1:1127,2\n202#1:1140,2\n69#1:294\n73#1:321\n76#1:348\n80#1:386\n84#1:424\n97#1:451\n101#1:478\n105#1:505\n109#1:516\n113#1:558\n117#1:596\n121#1:607\n125#1:622\n133#1:637\n141#1:652\n145#1:683\n151#1:732\n154#1:770\n157#1:808\n160#1:835\n163#1:846\n165#1:871\n168#1:884\n174#1:937\n178#1:964\n182#1:1002\n186#1:1013\n190#1:1044\n194#1:1082\n198#1:1120\n202#1:1131\n207#1:1162\n69#1:295,3\n73#1:322,3\n76#1:349,3\n80#1:387,3\n84#1:425,3\n97#1:452,3\n101#1:479,3\n105#1:506,3\n109#1:517,3\n113#1:559,3\n117#1:597,3\n121#1:608,3\n125#1:623,3\n133#1:638,3\n141#1:653,3\n145#1:684,3\n151#1:733,3\n154#1:771,3\n157#1:809,3\n160#1:836,3\n163#1:847,3\n165#1:872,3\n168#1:885,3\n174#1:938,3\n178#1:965,3\n182#1:1003,3\n186#1:1014,3\n190#1:1045,3\n194#1:1083,3\n198#1:1121,3\n202#1:1132,3\n207#1:1163,3\n73#1:301\n73#1:325,3\n76#1:328\n76#1:352,3\n80#1:355\n80#1:390,3\n84#1:393\n84#1:428,3\n97#1:431\n97#1:455,3\n101#1:458\n101#1:482,3\n105#1:485\n105#1:509,3\n113#1:527\n113#1:562,3\n117#1:565\n117#1:600,3\n145#1:663\n145#1:687,3\n154#1:739\n154#1:774,3\n157#1:777\n157#1:812,3\n160#1:815\n160#1:839,3\n178#1:944\n178#1:968,3\n182#1:971\n182#1:1006,3\n190#1:1024\n190#1:1048,3\n194#1:1051\n194#1:1086,3\n198#1:1089\n198#1:1124,3\n207#1:1142\n207#1:1166,3\n109#1:514,2\n109#1:520,5\n121#1:605,2\n121#1:611,5\n125#1:620,2\n125#1:626,5\n133#1:635,2\n133#1:641,5\n141#1:650,2\n141#1:656,5\n163#1:844,2\n163#1:850,5\n165#1:857,2\n165#1:875,5\n168#1:882,2\n168#1:888,5\n186#1:1011,2\n186#1:1017,5\n202#1:1129,2\n202#1:1135,5\n*E\n"})
public final class FileSystemNextModule extends Module {
    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.AppContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.AppContextLost();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // expo.modules.kotlin.modules.Module
    @NotNull
    public ModuleDefinitionData definition() {
        AnyType anyType;
        AnyType anyType2;
        AnyType anyType3;
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("FileSystemNext");
            moduleDefinitionBuilder.Constants(TuplesKt.to("documentDirectory", Uri.fromFile(getContext().getFilesDir()) + "/"), TuplesKt.to("cacheDirectory", Uri.fromFile(getContext().getCacheDir()) + "/"), TuplesKt.to("bundleDirectory", "asset:///"));
            AsyncFunctionBuilder asyncFunctionBuilderAsyncFunction = moduleDefinitionBuilder.AsyncFunction("downloadFileAsync");
            String name = asyncFunctionBuilderAsyncFunction.getName();
            TypeConverterProvider converters = asyncFunctionBuilderAsyncFunction.getConverters();
            AnyTypeProvider anyTypeProvider = AnyTypeProvider.INSTANCE;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(URI.class);
            Boolean bool = Boolean.FALSE;
            AnyType anyType4 = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass, bool));
            if (anyType4 == null) {
                anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(URI.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(URI.class);
                    }
                }), converters);
            }
            AnyType anyType5 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), bool));
            if (anyType5 == null) {
                anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemPath.class);
                    }
                }), converters);
            }
            asyncFunctionBuilderAsyncFunction.setAsyncFunctionComponent(new SuspendFunctionComponent(name, new AnyType[]{anyType4, anyType5}, new FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3(null)));
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(FileSystemFile.class);
            Module module = moduleDefinitionBuilder.getModule();
            if (module == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            AppContext appContext = module.getAppContext();
            String simpleName = JvmClassMappingKt.getJavaClass(orCreateKotlinClass2).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            AnyType anyType6 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType6 == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$$inlined$Class$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), null);
            } else {
                anyType = anyType6;
            }
            ClassComponentBuilder classComponentBuilder = new ClassComponentBuilder(appContext, simpleName, orCreateKotlinClass2, anyType, moduleDefinitionBuilder.getConverters());
            TypeConverterProvider converters2 = classComponentBuilder.getConverters();
            AnyType anyType7 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(URI.class), bool));
            if (anyType7 == null) {
                anyType7 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(URI.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Constructor$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(URI.class);
                    }
                }), converters2);
            }
            AnyType[] anyTypeArr = {anyType7};
            ReturnTypeProvider returnTypeProvider = ReturnTypeProvider.INSTANCE;
            ReturnType returnType = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(r10));
            if (returnType == null) {
                returnType = new ReturnType(Reflection.getOrCreateKotlinClass(r10));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType);
            }
            classComponentBuilder.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr, returnType, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Constructor$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return new FileSystemFile(new File(((URI) objArr[0]).getPath()));
                }
            }));
            TypeConverterProvider converters3 = classComponentBuilder.getConverters();
            AnyType anyType8 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType8 == null) {
                anyType8 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters3);
            }
            AnyType[] anyTypeArr2 = {anyType8};
            ReturnType returnType2 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType2 == null) {
                returnType2 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType2);
            }
            classComponentBuilder.getSyncFunctions().put("delete", new SyncFunctionComponent("delete", anyTypeArr2, returnType2, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws UnableToDeleteException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    FileSystemPath.delete$default((FileSystemFile) objArr[0], null, 1, null);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters4 = classComponentBuilder.getConverters();
            AnyType anyType9 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType9 == null) {
                anyType9 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters4);
            }
            AnyType[] anyTypeArr3 = {anyType9};
            ReturnType returnType3 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType3 == null) {
                returnType3 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType3);
            }
            classComponentBuilder.getSyncFunctions().put("validatePath", new SyncFunctionComponent("validatePath", anyTypeArr3, returnType3, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemFile) objArr[0]).validatePath();
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters5 = classComponentBuilder.getConverters();
            AnyType anyType10 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType10 == null) {
                anyType10 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters5);
            }
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(r5);
            Boolean bool2 = Boolean.TRUE;
            AnyType anyType11 = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass3, bool2));
            if (anyType11 == null) {
                anyType11 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(CreateOptions.class), true, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(CreateOptions.class);
                    }
                }), converters5);
            }
            AnyType[] anyTypeArr4 = {anyType10, anyType11};
            ReturnType returnType4 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType4 == null) {
                returnType4 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType4);
            }
            classComponentBuilder.getSyncFunctions().put("create", new SyncFunctionComponent("create", anyTypeArr4, returnType4, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws UnableToCreateException, InvalidTypeFileException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    CreateOptions createOptions = (CreateOptions) objArr[1];
                    FileSystemFile fileSystemFile = (FileSystemFile) obj;
                    if (createOptions == null) {
                        createOptions = new CreateOptions(false, false, 3, null);
                    }
                    fileSystemFile.create(createOptions);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters6 = classComponentBuilder.getConverters();
            AnyType anyType12 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType12 == null) {
                anyType12 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters6);
            }
            AnyType anyType13 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Either.class), bool));
            if (anyType13 == null) {
                anyType13 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Either.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        KTypeProjection.Companion companion = KTypeProjection.Companion;
                        return Reflection.typeOf(Either.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(TypedArray.class)));
                    }
                }), converters6);
            }
            AnyType[] anyTypeArr5 = {anyType12, anyType13};
            ReturnType returnType5 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType5 == null) {
                returnType5 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType5);
            }
            classComponentBuilder.getSyncFunctions().put("write", new SyncFunctionComponent("write", anyTypeArr5, returnType5, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws UnableToCreateException, InvalidTypeFileException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    Either either = (Either) objArr[1];
                    FileSystemFile fileSystemFile = (FileSystemFile) obj;
                    if (either.isFirstType(Reflection.getOrCreateKotlinClass(String.class))) {
                        fileSystemFile.write((String) either.getFirstType(Reflection.getOrCreateKotlinClass(String.class)));
                    }
                    if (either.isSecondType(Reflection.getOrCreateKotlinClass(TypedArray.class))) {
                        fileSystemFile.write((TypedArray) either.getSecondType(Reflection.getOrCreateKotlinClass(TypedArray.class)));
                    }
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters7 = classComponentBuilder.getConverters();
            AnyType anyType14 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType14 == null) {
                anyType14 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters7);
            }
            AnyType[] anyTypeArr6 = {anyType14};
            ReturnType returnType6 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType6 == null) {
                returnType6 = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType6);
            }
            classComponentBuilder.getSyncFunctions().put("text", new SyncFunctionComponent("text", anyTypeArr6, returnType6, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return ((FileSystemFile) objArr[0]).text();
                }
            }));
            TypeConverterProvider converters8 = classComponentBuilder.getConverters();
            AnyType anyType15 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType15 == null) {
                anyType15 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters8);
            }
            AnyType[] anyTypeArr7 = {anyType15};
            ReturnType returnType7 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType7 == null) {
                returnType7 = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType7);
            }
            classComponentBuilder.getSyncFunctions().put("base64", new SyncFunctionComponent("base64", anyTypeArr7, returnType7, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return ((FileSystemFile) objArr[0]).base64();
                }
            }));
            TypeConverterProvider converters9 = classComponentBuilder.getConverters();
            AnyType anyType16 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType16 == null) {
                anyType16 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters9);
            }
            AnyType[] anyTypeArr8 = {anyType16};
            ReturnType returnType8 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(byte[].class));
            if (returnType8 == null) {
                returnType8 = new ReturnType(Reflection.getOrCreateKotlinClass(byte[].class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(byte[].class), returnType8);
            }
            classComponentBuilder.getSyncFunctions().put("bytes", new SyncFunctionComponent("bytes", anyTypeArr8, returnType8, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return ((FileSystemFile) objArr[0]).bytes();
                }
            }));
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getKType(), "exists");
            AnyType[] anyTypeArr9 = {new AnyType(propertyComponentBuilderWithThis.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType9 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Boolean.class));
            if (returnType9 == null) {
                returnType9 = new ReturnType(Reflection.getOrCreateKotlinClass(Boolean.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Boolean.class), returnType9);
            }
            SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("get", anyTypeArr9, returnType9, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Property$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(((FileSystemFile) it[0]).getExists());
                }
            });
            syncFunctionComponent.setOwnerType(propertyComponentBuilderWithThis.getThisType());
            syncFunctionComponent.setCanTakeOwner(true);
            propertyComponentBuilderWithThis.setGetter(syncFunctionComponent);
            classComponentBuilder.getProperties().put("exists", propertyComponentBuilderWithThis);
            TypeConverterProvider converters10 = classComponentBuilder.getConverters();
            AnyType anyType17 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType17 == null) {
                anyType17 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$17
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters10);
            }
            AnyType anyType18 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r11), bool));
            if (anyType18 == null) {
                anyType18 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemPath.class);
                    }
                }), converters10);
            }
            AnyType[] anyTypeArr10 = {anyType17, anyType18};
            ReturnType returnType10 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType10 == null) {
                returnType10 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType10);
            }
            classComponentBuilder.getSyncFunctions().put("copy", new SyncFunctionComponent("copy", anyTypeArr10, returnType10, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemFile) objArr[0]).copy((FileSystemPath) objArr[1]);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters11 = classComponentBuilder.getConverters();
            AnyType anyType19 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType19 == null) {
                anyType19 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters11);
            }
            AnyType anyType20 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r11), bool));
            if (anyType20 == null) {
                anyType20 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(r11), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$21
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemPath.class);
                    }
                }), converters11);
            }
            AnyType[] anyTypeArr11 = {anyType19, anyType20};
            ReturnType returnType11 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType11 == null) {
                returnType11 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType11);
            }
            classComponentBuilder.getSyncFunctions().put("move", new SyncFunctionComponent("move", anyTypeArr11, returnType11, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws DestinationDoesNotExistException, CopyOrMoveDirectoryToFileException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemFile) objArr[0]).move((FileSystemPath) objArr[1]);
                    return Unit.INSTANCE;
                }
            }));
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis2 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getKType(), "uri");
            AnyType[] anyTypeArr12 = {new AnyType(propertyComponentBuilderWithThis2.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType12 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType12 == null) {
                returnType12 = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType12);
            }
            SyncFunctionComponent syncFunctionComponent2 = new SyncFunctionComponent("get", anyTypeArr12, returnType12, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Property$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return ((FileSystemFile) it[0]).asString();
                }
            });
            syncFunctionComponent2.setOwnerType(propertyComponentBuilderWithThis2.getThisType());
            syncFunctionComponent2.setCanTakeOwner(true);
            propertyComponentBuilderWithThis2.setGetter(syncFunctionComponent2);
            classComponentBuilder.getProperties().put("uri", propertyComponentBuilderWithThis2);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis3 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getKType(), "md5");
            AnyType[] anyTypeArr13 = {new AnyType(propertyComponentBuilderWithThis3.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType13 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType13 == null) {
                returnType13 = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType13);
            }
            SyncFunctionComponent syncFunctionComponent3 = new SyncFunctionComponent("get", anyTypeArr13, returnType13, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Property$3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        return ((FileSystemFile) it[0]).getMd5();
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
            syncFunctionComponent3.setOwnerType(propertyComponentBuilderWithThis3.getThisType());
            syncFunctionComponent3.setCanTakeOwner(true);
            propertyComponentBuilderWithThis3.setGetter(syncFunctionComponent3);
            classComponentBuilder.getProperties().put("md5", propertyComponentBuilderWithThis3);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis4 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getKType(), "size");
            AnyType[] anyTypeArr14 = {new AnyType(propertyComponentBuilderWithThis4.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType14 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Long.class));
            if (returnType14 == null) {
                returnType14 = new ReturnType(Reflection.getOrCreateKotlinClass(Long.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Long.class), returnType14);
            }
            SyncFunctionComponent syncFunctionComponent4 = new SyncFunctionComponent("get", anyTypeArr14, returnType14, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Property$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        return ((FileSystemFile) it[0]).getSize();
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
            syncFunctionComponent4.setOwnerType(propertyComponentBuilderWithThis4.getThisType());
            syncFunctionComponent4.setCanTakeOwner(true);
            propertyComponentBuilderWithThis4.setGetter(syncFunctionComponent4);
            classComponentBuilder.getProperties().put("size", propertyComponentBuilderWithThis4);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis5 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getKType(), ThomasState.TYPE);
            AnyType[] anyTypeArr15 = {new AnyType(propertyComponentBuilderWithThis5.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType15 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType15 == null) {
                returnType15 = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType15);
            }
            SyncFunctionComponent syncFunctionComponent5 = new SyncFunctionComponent("get", anyTypeArr15, returnType15, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Property$5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return ((FileSystemFile) it[0]).getType();
                }
            });
            syncFunctionComponent5.setOwnerType(propertyComponentBuilderWithThis5.getThisType());
            syncFunctionComponent5.setCanTakeOwner(true);
            propertyComponentBuilderWithThis5.setGetter(syncFunctionComponent5);
            classComponentBuilder.getProperties().put(ThomasState.TYPE, propertyComponentBuilderWithThis5);
            TypeConverterProvider converters12 = classComponentBuilder.getConverters();
            AnyType anyType21 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType21 == null) {
                anyType21 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$23
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters12);
            }
            AnyType[] anyTypeArr16 = {anyType21};
            ReturnType returnType16 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class));
            if (returnType16 == null) {
                returnType16 = new ReturnType(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), returnType16);
            }
            classComponentBuilder.getSyncFunctions().put("open", new SyncFunctionComponent("open", anyTypeArr16, returnType16, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$21$$inlined$Function$24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return new FileSystemFileHandle((FileSystemFile) objArr[0]);
                }
            }));
            moduleDefinitionBuilder.getClassData().add(classComponentBuilder.buildClass());
            KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class);
            Module module2 = moduleDefinitionBuilder.getModule();
            if (module2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            AppContext appContext2 = module2.getAppContext();
            String simpleName2 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass4).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            AnyType anyType22 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), bool));
            if (anyType22 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$$inlined$Class$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFileHandle.class);
                    }
                }), null);
            } else {
                anyType2 = anyType22;
            }
            ClassComponentBuilder classComponentBuilder2 = new ClassComponentBuilder(appContext2, simpleName2, orCreateKotlinClass4, anyType2, moduleDefinitionBuilder.getConverters());
            TypeConverterProvider converters13 = classComponentBuilder2.getConverters();
            AnyType anyType23 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), bool));
            if (anyType23 == null) {
                anyType23 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Constructor$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFile.class);
                    }
                }), converters13);
            }
            AnyType[] anyTypeArr17 = {anyType23};
            ReturnType returnType17 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(r10));
            if (returnType17 == null) {
                returnType17 = new ReturnType(Reflection.getOrCreateKotlinClass(r10));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(r10), returnType17);
            }
            classComponentBuilder2.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr17, returnType17, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Constructor$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return new FileSystemFileHandle((FileSystemFile) objArr[0]);
                }
            }));
            TypeConverterProvider converters14 = classComponentBuilder2.getConverters();
            AnyType anyType24 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), bool));
            if (anyType24 == null) {
                anyType24 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFileHandle.class);
                    }
                }), converters14);
            }
            AnyType anyType25 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Integer.class), bool));
            if (anyType25 == null) {
                anyType25 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Integer.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Integer.TYPE);
                    }
                }), converters14);
            }
            AnyType[] anyTypeArr18 = {anyType24, anyType25};
            ReturnType returnType18 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(byte[].class));
            if (returnType18 == null) {
                returnType18 = new ReturnType(Reflection.getOrCreateKotlinClass(byte[].class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(byte[].class), returnType18);
            }
            classComponentBuilder2.getSyncFunctions().put("readBytes", new SyncFunctionComponent("readBytes", anyTypeArr18, returnType18, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return ((FileSystemFileHandle) objArr[0]).read(((Number) objArr[1]).intValue());
                }
            }));
            TypeConverterProvider converters15 = classComponentBuilder2.getConverters();
            AnyType anyType26 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), bool));
            if (anyType26 == null) {
                anyType26 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFileHandle.class);
                    }
                }), converters15);
            }
            AnyType anyType27 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), bool));
            if (anyType27 == null) {
                anyType27 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(byte[].class);
                    }
                }), converters15);
            }
            AnyType[] anyTypeArr19 = {anyType26, anyType27};
            ReturnType returnType19 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType19 == null) {
                returnType19 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType19);
            }
            classComponentBuilder2.getSyncFunctions().put("writeBytes", new SyncFunctionComponent("writeBytes", anyTypeArr19, returnType19, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws UnableToWriteHandleException, UnableToReadHandleException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemFileHandle) objArr[0]).write((byte[]) objArr[1]);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters16 = classComponentBuilder2.getConverters();
            AnyType anyType28 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), bool));
            if (anyType28 == null) {
                anyType28 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemFileHandle.class);
                    }
                }), converters16);
            }
            AnyType[] anyTypeArr20 = {anyType28};
            ReturnType returnType20 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType20 == null) {
                returnType20 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType20);
            }
            classComponentBuilder2.getSyncFunctions().put(ReactMessageView.EVENT_CLOSE, new SyncFunctionComponent(ReactMessageView.EVENT_CLOSE, anyTypeArr20, returnType20, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Function$8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws IOException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemFileHandle) objArr[0]).close();
                    return Unit.INSTANCE;
                }
            }));
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis6 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "offset");
            AnyType[] anyTypeArr21 = {new AnyType(propertyComponentBuilderWithThis6.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType21 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Long.class));
            if (returnType21 == null) {
                returnType21 = new ReturnType(Reflection.getOrCreateKotlinClass(Long.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Long.class), returnType21);
            }
            SyncFunctionComponent syncFunctionComponent6 = new SyncFunctionComponent("get", anyTypeArr21, returnType21, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Property$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return ((FileSystemFileHandle) it[0]).getOffset();
                }
            });
            syncFunctionComponent6.setOwnerType(propertyComponentBuilderWithThis6.getThisType());
            syncFunctionComponent6.setCanTakeOwner(true);
            propertyComponentBuilderWithThis6.setGetter(syncFunctionComponent6);
            classComponentBuilder2.getProperties().put("offset", propertyComponentBuilderWithThis6);
            AnyType anyType29 = new AnyType(propertyComponentBuilderWithThis6.getThisType(), null, 2, 0 == true ? 1 : 0);
            AnyType anyType30 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Long.class), bool));
            if (anyType30 == null) {
                anyType30 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Long.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$set$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Long.TYPE);
                    }
                }), null);
            }
            AnyType[] anyTypeArr22 = {anyType29, anyType30};
            ReturnType returnType22 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType22 == null) {
                returnType22 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType22);
            }
            SyncFunctionComponent syncFunctionComponent7 = new SyncFunctionComponent(AttributeMutation.ATTRIBUTE_ACTION_SET, anyTypeArr22, returnType22, new Function1<Object[], Unit>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$set$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] it) throws IOException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object obj = it[0];
                    Object obj2 = it[1];
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    ((FileSystemFileHandle) obj).setOffset(Long.valueOf(((Long) obj2).longValue()));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) throws IOException {
                    invoke2(objArr);
                    return Unit.INSTANCE;
                }
            });
            syncFunctionComponent7.setOwnerType(propertyComponentBuilderWithThis6.getThisType());
            syncFunctionComponent7.setCanTakeOwner(true);
            propertyComponentBuilderWithThis6.setSetter(syncFunctionComponent7);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis7 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "size");
            AnyType[] anyTypeArr23 = {new AnyType(propertyComponentBuilderWithThis7.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType23 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Long.class));
            if (returnType23 == null) {
                returnType23 = new ReturnType(Reflection.getOrCreateKotlinClass(Long.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Long.class), returnType23);
            }
            SyncFunctionComponent syncFunctionComponent8 = new SyncFunctionComponent("get", anyTypeArr23, returnType23, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$29$$inlined$Property$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return ((FileSystemFileHandle) it[0]).getSize();
                }
            });
            syncFunctionComponent8.setOwnerType(propertyComponentBuilderWithThis7.getThisType());
            syncFunctionComponent8.setCanTakeOwner(true);
            propertyComponentBuilderWithThis7.setGetter(syncFunctionComponent8);
            classComponentBuilder2.getProperties().put("size", propertyComponentBuilderWithThis7);
            moduleDefinitionBuilder.getClassData().add(classComponentBuilder2.buildClass());
            KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(FileSystemDirectory.class);
            Module module3 = moduleDefinitionBuilder.getModule();
            if (module3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            AppContext appContext3 = module3.getAppContext();
            String simpleName3 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass5).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
            AnyType anyType31 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), bool));
            if (anyType31 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$$inlined$Class$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemDirectory.class);
                    }
                }), null);
            } else {
                anyType3 = anyType31;
            }
            ClassComponentBuilder classComponentBuilder3 = new ClassComponentBuilder(appContext3, simpleName3, orCreateKotlinClass5, anyType3, moduleDefinitionBuilder.getConverters());
            TypeConverterProvider converters17 = classComponentBuilder3.getConverters();
            AnyType anyType32 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r7), bool));
            if (anyType32 == null) {
                anyType32 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(URI.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Constructor$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(URI.class);
                    }
                }), converters17);
            }
            AnyType[] anyTypeArr24 = {anyType32};
            ReturnType returnType24 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(r10));
            if (returnType24 == null) {
                returnType24 = new ReturnType(Reflection.getOrCreateKotlinClass(r10));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(r10), returnType24);
            }
            classComponentBuilder3.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr24, returnType24, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Constructor$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return new FileSystemDirectory(new File(((URI) objArr[0]).getPath()));
                }
            }));
            TypeConverterProvider converters18 = classComponentBuilder3.getConverters();
            AnyType anyType33 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), bool));
            if (anyType33 == null) {
                anyType33 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemDirectory.class);
                    }
                }), converters18);
            }
            AnyType[] anyTypeArr25 = {anyType33};
            ReturnType returnType25 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType25 == null) {
                returnType25 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType25);
            }
            classComponentBuilder3.getSyncFunctions().put("delete", new SyncFunctionComponent("delete", anyTypeArr25, returnType25, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws UnableToDeleteException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    FileSystemPath.delete$default((FileSystemDirectory) objArr[0], null, 1, null);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters19 = classComponentBuilder3.getConverters();
            AnyType anyType34 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), bool));
            if (anyType34 == null) {
                anyType34 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemDirectory.class);
                    }
                }), converters19);
            }
            AnyType anyType35 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r5), bool2));
            if (anyType35 == null) {
                anyType35 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(r5), true, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(CreateOptions.class);
                    }
                }), converters19);
            }
            AnyType[] anyTypeArr26 = {anyType34, anyType35};
            ReturnType returnType26 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType26 == null) {
                returnType26 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType26);
            }
            classComponentBuilder3.getSyncFunctions().put("create", new SyncFunctionComponent("create", anyTypeArr26, returnType26, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws UnableToCreateException, InvalidTypeFolderException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    CreateOptions createOptions = (CreateOptions) objArr[1];
                    FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj;
                    if (createOptions == null) {
                        createOptions = new CreateOptions(false, false, 3, null);
                    }
                    fileSystemDirectory.create(createOptions);
                    return Unit.INSTANCE;
                }
            }));
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis8 = new PropertyComponentBuilderWithThis(classComponentBuilder3.getOwnerType().getKType(), "exists");
            AnyType[] anyTypeArr27 = {new AnyType(propertyComponentBuilderWithThis8.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType27 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Boolean.class));
            if (returnType27 == null) {
                returnType27 = new ReturnType(Reflection.getOrCreateKotlinClass(Boolean.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Boolean.class), returnType27);
            }
            SyncFunctionComponent syncFunctionComponent9 = new SyncFunctionComponent("get", anyTypeArr27, returnType27, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Property$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(((FileSystemDirectory) it[0]).getExists());
                }
            });
            syncFunctionComponent9.setOwnerType(propertyComponentBuilderWithThis8.getThisType());
            syncFunctionComponent9.setCanTakeOwner(true);
            propertyComponentBuilderWithThis8.setGetter(syncFunctionComponent9);
            classComponentBuilder3.getProperties().put("exists", propertyComponentBuilderWithThis8);
            TypeConverterProvider converters20 = classComponentBuilder3.getConverters();
            AnyType anyType36 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), bool));
            if (anyType36 == null) {
                anyType36 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemDirectory.class);
                    }
                }), converters20);
            }
            AnyType[] anyTypeArr28 = {anyType36};
            ReturnType returnType28 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType28 == null) {
                returnType28 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType28);
            }
            classComponentBuilder3.getSyncFunctions().put("validatePath", new SyncFunctionComponent("validatePath", anyTypeArr28, returnType28, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemDirectory) objArr[0]).validatePath();
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters21 = classComponentBuilder3.getConverters();
            AnyType anyType37 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), bool));
            if (anyType37 == null) {
                anyType37 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemDirectory.class);
                    }
                }), converters21);
            }
            AnyType anyType38 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r11), bool));
            if (anyType38 == null) {
                anyType38 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(r11), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemPath.class);
                    }
                }), converters21);
            }
            AnyType[] anyTypeArr29 = {anyType37, anyType38};
            ReturnType returnType29 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType29 == null) {
                returnType29 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType29);
            }
            classComponentBuilder3.getSyncFunctions().put("copy", new SyncFunctionComponent("copy", anyTypeArr29, returnType29, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemDirectory) objArr[0]).copy((FileSystemPath) objArr[1]);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters22 = classComponentBuilder3.getConverters();
            AnyType anyType39 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), bool));
            if (anyType39 == null) {
                anyType39 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemDirectory.class);
                    }
                }), converters22);
            }
            AnyType anyType40 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r11), bool));
            if (anyType40 == null) {
                anyType40 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(r11), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$12
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemPath.class);
                    }
                }), converters22);
            }
            AnyType[] anyTypeArr30 = {anyType39, anyType40};
            ReturnType returnType30 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType30 == null) {
                returnType30 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType30);
            }
            classComponentBuilder3.getSyncFunctions().put("move", new SyncFunctionComponent("move", anyTypeArr30, returnType30, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws DestinationDoesNotExistException, CopyOrMoveDirectoryToFileException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    ((FileSystemDirectory) objArr[0]).move((FileSystemPath) objArr[1]);
                    return Unit.INSTANCE;
                }
            }));
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis9 = new PropertyComponentBuilderWithThis(classComponentBuilder3.getOwnerType().getKType(), "uri");
            AnyType[] anyTypeArr31 = {new AnyType(propertyComponentBuilderWithThis9.getThisType(), null, 2, 0 == true ? 1 : 0)};
            ReturnType returnType31 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType31 == null) {
                returnType31 = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType31);
            }
            SyncFunctionComponent syncFunctionComponent10 = new SyncFunctionComponent("get", anyTypeArr31, returnType31, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Property$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return ((FileSystemDirectory) it[0]).asString();
                }
            });
            syncFunctionComponent10.setOwnerType(propertyComponentBuilderWithThis9.getThisType());
            syncFunctionComponent10.setCanTakeOwner(true);
            propertyComponentBuilderWithThis9.setGetter(syncFunctionComponent10);
            classComponentBuilder3.getProperties().put("uri", propertyComponentBuilderWithThis9);
            TypeConverterProvider converters23 = classComponentBuilder3.getConverters();
            AnyType anyType41 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), bool));
            if (anyType41 == null) {
                anyType41 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemDirectory.class);
                    }
                }), converters23);
            }
            AnyType[] anyTypeArr32 = {anyType41};
            ReturnType returnType32 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(List.class));
            if (returnType32 == null) {
                returnType32 = new ReturnType(Reflection.getOrCreateKotlinClass(List.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(List.class), returnType32);
            }
            classComponentBuilder3.getSyncFunctions().put("listAsRecords", new SyncFunctionComponent("listAsRecords", anyTypeArr32, returnType32, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$39$$inlined$Function$15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return ((FileSystemDirectory) objArr[0]).listAsRecords();
                }
            }));
            moduleDefinitionBuilder.getClassData().add(classComponentBuilder3.buildClass());
            ModuleDefinitionData moduleDefinitionDataBuildModule = moduleDefinitionBuilder.buildModule();
            Trace.endSection();
            return moduleDefinitionDataBuildModule;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
