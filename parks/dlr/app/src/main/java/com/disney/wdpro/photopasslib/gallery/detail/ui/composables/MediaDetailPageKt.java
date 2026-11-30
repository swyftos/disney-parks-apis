package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.ExoPlayer;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.CtaButtonRowStyle;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.CtaButtonRowUiState;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.MediaDetailPageUiState;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.LoaderKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u008c\u0003\u0010\"\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\t2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u00042#\b\u0002\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010)\u001a\u00020\u0006H\u0003¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\u0006H\u0003¢\u0006\u0004\b+\u0010*\u001a\u000f\u0010,\u001a\u00020\u0006H\u0003¢\u0006\u0004\b,\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/MediaDetailPageUiState;", "state", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v;", "", "Lkotlin/ExtensionFunctionType;", "photoContent", "Lkotlin/Function0;", "videoPosterContent", "Landroidx/compose/ui/e;", "modifier", "onTapMedia", "onPlayClick", "onPauseClick", "onSeekStart", "", "Lkotlin/ParameterName;", "name", "positionMs", "onSeek", "onSeekEnd", "onCloseClick", "onBuyClick", "onDownloadClick", "onPhotoGiftsClick", "onMoreClick", "onCancelDownloadClick", "onDismissDownloadCompleteToast", "onMediumResClick", "onHighResClick", "onCancelResolutionDialog", "onDismissResolutionDialog", "MediaDetailPage", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/MediaDetailPageUiState;Landroidx/media3/exoplayer/ExoPlayer;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;IIII)V", "", "isLandscape", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageDimensions;", "mediaDetailPageDimensions", "(ZLn1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageDimensions;", "MediaDetailPagePicturePreview", "(Ln1/m;I)V", "MediaDetailPageVideoDownloadingPreview", "MediaDetailPageLoadingPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaDetailPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDetailPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,330:1\n1282#2,6:331\n1282#2,6:337\n1282#2,6:343\n1282#2,6:349\n1282#2,6:355\n1282#2,6:361\n1282#2,6:367\n1282#2,6:373\n1282#2,6:379\n1282#2,6:385\n1282#2,6:391\n1282#2,6:397\n1282#2,6:403\n1282#2,6:409\n1282#2,6:415\n1282#2,6:421\n1282#2,6:427\n1282#2,6:516\n1282#2,6:522\n75#3:433\n70#4:434\n67#4,9:435\n77#4:515\n70#4:528\n67#4,9:529\n77#4:568\n80#5,6:444\n87#5,3:459\n90#5,2:468\n80#5,6:481\n87#5,3:496\n90#5,2:505\n94#5:510\n94#5:514\n80#5,6:538\n87#5,3:553\n90#5,2:562\n94#5:567\n391#6,9:450\n400#6:470\n391#6,9:487\n400#6,3:507\n401#6,2:512\n391#6,9:544\n400#6,3:564\n4360#7,6:462\n4360#7,6:499\n4360#7,6:556\n87#8:471\n84#8,9:472\n94#8:511\n*S KotlinDebug\n*F\n+ 1 MediaDetailPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageKt\n*L\n93#1:331,6\n94#1:337,6\n95#1:343,6\n96#1:349,6\n97#1:355,6\n98#1:361,6\n99#1:367,6\n100#1:373,6\n101#1:379,6\n102#1:385,6\n103#1:391,6\n104#1:397,6\n105#1:403,6\n106#1:409,6\n107#1:415,6\n108#1:421,6\n109#1:427,6\n275#1:516,6\n144#1:522,6\n118#1:433\n121#1:434\n121#1:435,9\n121#1:515\n141#1:528\n141#1:529,9\n141#1:568\n121#1:444,6\n121#1:459,3\n121#1:468,2\n184#1:481,6\n184#1:496,3\n184#1:505,2\n184#1:510\n121#1:514\n141#1:538,6\n141#1:553,3\n141#1:562,2\n141#1:567\n121#1:450,9\n121#1:470\n184#1:487,9\n184#1:507,3\n121#1:512,2\n141#1:544,9\n141#1:564,3\n121#1:462,6\n184#1:499,6\n141#1:556,6\n184#1:471\n184#1:472,9\n184#1:511\n*E\n"})
public final class MediaDetailPageKt {
    /* JADX WARN: Code duplicated, block: B:101:0x013e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0141  */
    /* JADX WARN: Code duplicated, block: B:104:0x0146  */
    /* JADX WARN: Code duplicated, block: B:107:0x0150  */
    /* JADX WARN: Code duplicated, block: B:109:0x0157  */
    /* JADX WARN: Code duplicated, block: B:111:0x015b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0165  */
    /* JADX WARN: Code duplicated, block: B:114:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0176  */
    /* JADX WARN: Code duplicated, block: B:120:0x0179  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0187  */
    /* JADX WARN: Code duplicated, block: B:125:0x018a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0191  */
    /* JADX WARN: Code duplicated, block: B:130:0x019b  */
    /* JADX WARN: Code duplicated, block: B:131:0x019e  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:162:0x0203  */
    /* JADX WARN: Code duplicated, block: B:164:0x0209  */
    /* JADX WARN: Code duplicated, block: B:166:0x020f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0212  */
    /* JADX WARN: Code duplicated, block: B:171:0x021c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0221  */
    /* JADX WARN: Code duplicated, block: B:174:0x0227  */
    /* JADX WARN: Code duplicated, block: B:176:0x022d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0230  */
    /* JADX WARN: Code duplicated, block: B:181:0x023a  */
    /* JADX WARN: Code duplicated, block: B:182:0x023f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0245  */
    /* JADX WARN: Code duplicated, block: B:186:0x024b  */
    /* JADX WARN: Code duplicated, block: B:187:0x024e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0258 A[PHI: r29
  0x0258: PHI (r29v20 int) = (r29v5 int), (r29v8 int), (r29v9 int) binds: [B:190:0x0256, B:198:0x026c, B:197:0x0269] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:193:0x025d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0263  */
    /* JADX WARN: Code duplicated, block: B:197:0x0269  */
    /* JADX WARN: Code duplicated, block: B:198:0x026c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0275  */
    /* JADX WARN: Code duplicated, block: B:202:0x027e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0282  */
    /* JADX WARN: Code duplicated, block: B:206:0x028c  */
    /* JADX WARN: Code duplicated, block: B:207:0x028f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0294  */
    /* JADX WARN: Code duplicated, block: B:212:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:215:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:217:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:228:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:231:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x02df  */
    /* JADX WARN: Code duplicated, block: B:233:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:235:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:240:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:242:0x030b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0318  */
    /* JADX WARN: Code duplicated, block: B:247:0x0324  */
    /* JADX WARN: Code duplicated, block: B:249:0x0330  */
    /* JADX WARN: Code duplicated, block: B:251:0x0333  */
    /* JADX WARN: Code duplicated, block: B:253:0x033f  */
    /* JADX WARN: Code duplicated, block: B:255:0x034b  */
    /* JADX WARN: Code duplicated, block: B:257:0x034f  */
    /* JADX WARN: Code duplicated, block: B:259:0x035b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0367  */
    /* JADX WARN: Code duplicated, block: B:263:0x036b  */
    /* JADX WARN: Code duplicated, block: B:265:0x0377  */
    /* JADX WARN: Code duplicated, block: B:267:0x0387  */
    /* JADX WARN: Code duplicated, block: B:269:0x038c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0398  */
    /* JADX WARN: Code duplicated, block: B:273:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:275:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:277:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:279:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:281:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:283:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:285:0x03df  */
    /* JADX WARN: Code duplicated, block: B:287:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:289:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:291:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:293:0x0400  */
    /* JADX WARN: Code duplicated, block: B:295:0x040e  */
    /* JADX WARN: Code duplicated, block: B:297:0x041c  */
    /* JADX WARN: Code duplicated, block: B:299:0x0422  */
    /* JADX WARN: Code duplicated, block: B:301:0x042e  */
    /* JADX WARN: Code duplicated, block: B:303:0x043f  */
    /* JADX WARN: Code duplicated, block: B:305:0x0445  */
    /* JADX WARN: Code duplicated, block: B:307:0x0453  */
    /* JADX WARN: Code duplicated, block: B:310:0x0462  */
    /* JADX WARN: Code duplicated, block: B:312:0x0469  */
    /* JADX WARN: Code duplicated, block: B:314:0x0475  */
    /* JADX WARN: Code duplicated, block: B:316:0x0483  */
    /* JADX WARN: Code duplicated, block: B:318:0x0487  */
    /* JADX WARN: Code duplicated, block: B:320:0x0493  */
    /* JADX WARN: Code duplicated, block: B:322:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:324:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:326:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:328:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:330:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:332:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:334:0x04da  */
    /* JADX WARN: Code duplicated, block: B:337:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:340:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:342:0x0503  */
    /* JADX WARN: Code duplicated, block: B:345:0x050c  */
    /* JADX WARN: Code duplicated, block: B:348:0x052b  */
    /* JADX WARN: Code duplicated, block: B:350:0x054d  */
    /* JADX WARN: Code duplicated, block: B:352:0x0550  */
    /* JADX WARN: Code duplicated, block: B:355:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:358:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:359:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:362:0x05de  */
    /* JADX WARN: Code duplicated, block: B:364:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:367:0x0605  */
    /* JADX WARN: Code duplicated, block: B:368:0x0617  */
    /* JADX WARN: Code duplicated, block: B:371:0x0674  */
    /* JADX WARN: Code duplicated, block: B:373:0x0696  */
    /* JADX WARN: Code duplicated, block: B:376:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:378:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:379:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:382:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:383:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:386:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:389:0x0721  */
    /* JADX WARN: Code duplicated, block: B:392:0x072d  */
    /* JADX WARN: Code duplicated, block: B:393:0x0731  */
    /* JADX WARN: Code duplicated, block: B:396:0x0752  */
    /* JADX WARN: Code duplicated, block: B:398:0x0760  */
    /* JADX WARN: Code duplicated, block: B:401:0x077f  */
    /* JADX WARN: Code duplicated, block: B:405:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:408:0x07da  */
    /* JADX WARN: Code duplicated, block: B:410:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:411:0x0837  */
    /* JADX WARN: Code duplicated, block: B:413:0x0883  */
    /* JADX WARN: Code duplicated, block: B:415:0x0889  */
    /* JADX WARN: Code duplicated, block: B:417:0x0895  */
    /* JADX WARN: Code duplicated, block: B:418:0x0898  */
    /* JADX WARN: Code duplicated, block: B:421:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:424:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:426:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:429:0x0905  */
    /* JADX WARN: Code duplicated, block: B:431:0x0911  */
    /* JADX WARN: Code duplicated, block: B:434:0x093b  */
    /* JADX WARN: Code duplicated, block: B:435:0x0957 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:436:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:92:0x011f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final void MediaDetailPage(@NotNull final MediaDetailPageUiState mediaDetailPageUiState, @Nullable final ExoPlayer exoPlayer, @NotNull final Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> function3, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, @Nullable Function0<Unit> function4, @Nullable Function0<Unit> function5, @Nullable Function1<? super Long, Unit> function6, @Nullable Function1<? super Long, Unit> function7, @Nullable Function0<Unit> function8, @Nullable Function0<Unit> function9, @Nullable Function0<Unit> function10, @Nullable Function0<Unit> function11, @Nullable Function0<Unit> function12, @Nullable Function0<Unit> function13, @Nullable Function0<Unit> function14, @Nullable Function0<Unit> function15, @Nullable Function0<Unit> function16, @Nullable Function0<Unit> function17, @Nullable Function0<Unit> function18, @Nullable n1.m mVar, final int i, final int i2, final int i3, final int i4) {
        int i5;
        androidx.compose.ui.e eVar2;
        int i6;
        Function0<Unit> function19;
        int i7;
        int i8;
        Function0<Unit> function20;
        int i9;
        int i10;
        Function0<Unit> function21;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        boolean z;
        n1.m mVar2;
        final Function0<Unit> function22;
        final Function1<? super Long, Unit> function23;
        final Function0<Unit> function24;
        final Function0<Unit> function25;
        final Function0<Unit> function26;
        final Function0<Unit> function27;
        final Function0<Unit> function28;
        final Function0<Unit> function29;
        final Function0<Unit> function30;
        final Function0<Unit> function31;
        final Function0<Unit> function32;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function33;
        final Function0<Unit> function34;
        final Function0<Unit> function35;
        final Function1<? super Long, Unit> function36;
        final Function0<Unit> function37;
        final Function0<Unit> function38;
        w3 w3VarC;
        Function2 function39;
        w3 w3Var;
        final androidx.compose.ui.e eVar4;
        final Function0<Unit> function40;
        Function0<Unit> function41;
        Function0<Unit> function42;
        int i47;
        final Function0<Unit> function43;
        final Function0<Unit> function44;
        Function0<Unit> function45;
        boolean z2;
        MediaDetailPageDimensions mediaDetailPageDimensions;
        boolean z3;
        b2.e.a aVar;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.foundation.layout.w wVar;
        boolean z4;
        androidx.compose.ui.e eVarF;
        androidx.compose.ui.e.a aVar2;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        androidx.compose.foundation.layout.g0 g0Var;
        CtaButtonRowStyle ctaButtonRowStyle;
        androidx.compose.ui.e eVarD;
        b2.e eVarO;
        androidx.compose.ui.e eVarH;
        androidx.compose.ui.e eVarH2;
        w3 w3VarC2;
        Object objN;
        Object objN2;
        Object objN3;
        Object objN4;
        Object objN5;
        Object objN6;
        Object objN7;
        Object objN8;
        Object objN9;
        Object objN10;
        Object objN11;
        Object objN12;
        Object objN13;
        Object objN14;
        Object objN15;
        Object objN16;
        Object objN17;
        Intrinsics.checkNotNullParameter(mediaDetailPageUiState, "state");
        Intrinsics.checkNotNullParameter(function3, "photoContent");
        Intrinsics.checkNotNullParameter(function2, "videoPosterContent");
        n1.m mVarA3 = mVar.A(-1137829032);
        if ((i & 6) == 0) {
            i5 = (mVarA3.changed(mediaDetailPageUiState) ? 4 : 2) | i;
        } else {
            i5 = i;
        }
        if ((i & 48) == 0) {
            i5 |= mVarA3.P(exoPlayer) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= mVarA3.P(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= mVarA3.P(function2) ? 2048 : 1024;
        }
        int i48 = i4 & 16;
        if (i48 == 0) {
            if ((i & 24576) == 0) {
                eVar2 = eVar;
                i5 |= mVarA3.changed(eVar2) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= 196608;
                function19 = function0;
            } else {
                function19 = function0;
                if ((i & 196608) == 0) {
                    if (mVarA3.P(function19)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i5 |= i7;
                }
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                function20 = function1;
            } else {
                function20 = function1;
                if ((i & 1572864) == 0) {
                    if (mVarA3.P(function20)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
                function21 = function4;
            } else {
                function21 = function4;
                if ((i & 12582912) == 0) {
                    if (mVarA3.P(function21)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (mVarA3.P(function5)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            i15 = 805306368;
            if (i14 != 0) {
                if ((i & 805306368) == 0) {
                    if (mVarA3.P(function6)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i5 |= i16;
                }
                i17 = i4 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (mVarA3.P(function7)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i4 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (mVarA3.P(function8)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i4 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (mVarA3.P(function9)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i4 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (mVarA3.P(function10) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                i29 = i4 & 16384;
                if (i29 != 0) {
                    i30 = i28;
                    if ((i2 & 24576) == 0) {
                        if (mVarA3.P(function11)) {
                            i31 = 16384;
                        } else {
                            i31 = 8192;
                        }
                        i30 |= i31;
                    }
                    i32 = i4 & 32768;
                    if (i32 != 0) {
                        i30 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (mVarA3.P(function12)) {
                            i33 = 131072;
                        } else {
                            i33 = 65536;
                        }
                        i30 |= i33;
                    }
                    i34 = i4 & 65536;
                    if (i34 != 0) {
                        i30 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (mVarA3.P(function13)) {
                            i35 = 1048576;
                        } else {
                            i35 = 524288;
                        }
                        i30 |= i35;
                    }
                    i36 = i4 & 131072;
                    if (i36 != 0) {
                        i30 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (mVarA3.P(function14)) {
                            i37 = 8388608;
                        } else {
                            i37 = 4194304;
                        }
                        i30 |= i37;
                    }
                    i38 = i4 & 262144;
                    if (i38 != 0) {
                        i30 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (mVarA3.P(function15)) {
                            i39 = 67108864;
                        } else {
                            i39 = 33554432;
                        }
                        i30 |= i39;
                    }
                    i40 = i4 & 524288;
                    if (i40 == 0) {
                        i30 |= i15;
                    } else if ((i2 & 805306368) == 0) {
                        if (mVarA3.P(function16)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i30 |= i15;
                    }
                    i41 = i30;
                    i42 = i4 & 1048576;
                    if (i42 != 0) {
                        i43 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if (mVarA3.P(function17)) {
                            i44 = 4;
                        } else {
                            i44 = 2;
                        }
                        i43 = i3 | i44;
                    } else {
                        i43 = i3;
                    }
                    i45 = i4 & 2097152;
                    if (i45 != 0) {
                        i43 |= 48;
                    } else if ((i3 & 48) == 0) {
                        if (mVarA3.P(function18)) {
                            i46 = 32;
                        } else {
                            i46 = 16;
                        }
                        i43 |= i46;
                    }
                    if ((i5 & 306783379) != 306783378 && (306783379 & i41) == 306783378 && (i43 & 19) == 18) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (mVarA3.e(z, i5 & 1)) {
                        if (i48 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i6 != 0) {
                            objN17 = mVarA3.N();
                            if (objN17 == n1.m.a.a()) {
                                objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN17);
                            }
                            function19 = (Function0) objN17;
                        }
                        if (i8 != 0) {
                            objN16 = mVarA3.N();
                            if (objN16 == n1.m.a.a()) {
                                objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN16);
                            }
                            function20 = (Function0) objN16;
                        }
                        if (i10 != 0) {
                            objN15 = mVarA3.N();
                            if (objN15 == n1.m.a.a()) {
                                objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN15);
                            }
                            function40 = (Function0) objN15;
                        } else {
                            function40 = function21;
                        }
                        if (i12 != 0) {
                            objN14 = mVarA3.N();
                            if (objN14 == n1.m.a.a()) {
                                objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN14);
                            }
                            function22 = (Function0) objN14;
                        } else {
                            function22 = function5;
                        }
                        if (i14 != 0) {
                            objN13 = mVarA3.N();
                            if (objN13 == n1.m.a.a()) {
                                objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                                    public final Object invoke(Object obj) {
                                        return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA3.G(objN13);
                            }
                            function23 = (Function1) objN13;
                        } else {
                            function23 = function6;
                        }
                        if (i17 != 0) {
                            objN12 = mVarA3.N();
                            if (objN12 == n1.m.a.a()) {
                                objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                                    public final Object invoke(Object obj) {
                                        return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA3.G(objN12);
                            }
                            Function0<Unit> function46 = function19;
                            function36 = (Function1) objN12;
                            function41 = function46;
                        } else {
                            function41 = function19;
                            function36 = function7;
                        }
                        if (i20 != 0) {
                            objN11 = mVarA3.N();
                            if (objN11 == n1.m.a.a()) {
                                objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN11);
                            }
                            Function0<Unit> function47 = function20;
                            function37 = (Function0) objN11;
                            function42 = function47;
                        } else {
                            function42 = function20;
                            function37 = function8;
                        }
                        if (i23 != 0) {
                            objN10 = mVarA3.N();
                            if (objN10 == n1.m.a.a()) {
                                objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN10);
                            }
                            function24 = (Function0) objN10;
                        } else {
                            function24 = function9;
                        }
                        if (i26 != 0) {
                            objN9 = mVarA3.N();
                            if (objN9 == n1.m.a.a()) {
                                objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN9);
                            }
                            function25 = (Function0) objN9;
                        } else {
                            function25 = function10;
                        }
                        if (i29 != 0) {
                            objN8 = mVarA3.N();
                            if (objN8 == n1.m.a.a()) {
                                objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN8);
                            }
                            function38 = (Function0) objN8;
                        } else {
                            function38 = function11;
                        }
                        if (i32 != 0) {
                            objN7 = mVarA3.N();
                            if (objN7 == n1.m.a.a()) {
                                objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN7);
                            }
                            function26 = (Function0) objN7;
                        } else {
                            function26 = function12;
                        }
                        if (i34 != 0) {
                            objN6 = mVarA3.N();
                            if (objN6 == n1.m.a.a()) {
                                objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN6);
                            }
                            function27 = (Function0) objN6;
                            i47 = i42;
                        } else {
                            i47 = i42;
                            function27 = function13;
                        }
                        if (i36 != 0) {
                            objN5 = mVarA3.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN5);
                            }
                            function43 = (Function0) objN5;
                        } else {
                            function43 = function14;
                        }
                        if (i38 != 0) {
                            objN4 = mVarA3.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN4);
                            }
                            function29 = (Function0) objN4;
                        } else {
                            function29 = function15;
                        }
                        if (i40 != 0) {
                            objN3 = mVarA3.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN3);
                            }
                            function30 = (Function0) objN3;
                        } else {
                            function30 = function16;
                        }
                        if (i47 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function31 = (Function0) objN2;
                        } else {
                            function31 = function17;
                        }
                        if (i45 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function32 = (Function0) objN;
                        } else {
                            function32 = function18;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
                        }
                        if (mediaDetailPageUiState.isLoading()) {
                            mVarA3.s(-1181879235);
                            LoaderKt.DisneyLoader(mVarA3, 0);
                            mVarA3.q();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            w3VarC2 = mVarA3.C();
                            if (w3VarC2 != null) {
                                return;
                            }
                            final Function0<Unit> function48 = function41;
                            final Function0<Unit> function49 = function42;
                            function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                                public final Object invoke(Object obj, Object obj2) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function48, function49, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            };
                            w3Var = w3VarC2;
                        } else {
                            function45 = function43;
                            mVarA3.s(-1187974486);
                            mVarA3.q();
                            final Function0<Unit> function50 = function42;
                            if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                                function44 = function41;
                                z2 = true;
                            } else {
                                function44 = function41;
                                z2 = false;
                            }
                            mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                            z3 = z2;
                            int i49 = i5;
                            final Function0<Unit> function51 = function40;
                            androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            aVar = b2.e.a;
                            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                            n1.i0 i0VarF = mVarA3.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarD2);
                            z2.g.a aVar3 = z2.g.k0;
                            androidx.compose.ui.e eVar5 = eVar4;
                            function0A = aVar3.a();
                            if (mVarA3.B() == null) {
                                n1.h.d();
                            }
                            mVarA3.k();
                            if (mVarA3.z()) {
                                mVarA3.T(function0A);
                            } else {
                                mVarA3.g();
                            }
                            mVarA = z4.a(mVarA3);
                            z4.b(mVarA, d0VarI, aVar3.e());
                            z4.b(mVarA, i0VarF, aVar3.g());
                            function2B = aVar3.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE, aVar3.f());
                            wVar = androidx.compose.foundation.layout.w.a;
                            if (z3) {
                                z4 = true;
                                eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                            } else {
                                z4 = true;
                                eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                            }
                            function34 = function50;
                            MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function50, function51, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                            mVar2 = mVarA3;
                            if (mediaDetailPageUiState.isChromeVisible()) {
                                mVar2.s(-975999407);
                                CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                            } else {
                                mVar2.s(-983948272);
                            }
                            mVar2.q();
                            if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                                mVar2.s(-975721337);
                                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                                if (z3) {
                                    eVarO = aVar.m();
                                } else {
                                    eVarO = aVar.o();
                                }
                                eVarH = wVar.h(aVar4, eVarO);
                                if (z3) {
                                    eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                                } else {
                                    eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                                }
                                DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                            } else {
                                mVar2.s(-983948272);
                            }
                            mVar2.q();
                            aVar2 = androidx.compose.ui.e.a;
                            androidx.compose.ui.e eVarH3 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                            iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                            n1.i0 i0VarF2 = mVar2.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarH3);
                            function0A2 = aVar3.a();
                            if (mVar2.B() == null) {
                                n1.h.d();
                            }
                            mVar2.k();
                            if (mVar2.z()) {
                                mVar2.T(function0A2);
                            } else {
                                mVar2.g();
                            }
                            mVarA2 = z4.a(mVar2);
                            z4.b(mVarA2, d0VarA, aVar3.e());
                            z4.b(mVarA2, i0VarF2, aVar3.g());
                            function2B2 = aVar3.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                                mVarA2.G(Integer.valueOf(iHashCode2));
                                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                            }
                            z4.b(mVarA2, eVarE2, aVar3.f());
                            g0Var = androidx.compose.foundation.layout.g0.a;
                            if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO || !mediaDetailPageUiState.isChromeVisible()) {
                                mVar2.s(1867457190);
                            } else {
                                mVar2.s(1876820337);
                                VideoControlsKt.VideoControls(mediaDetailPageUiState.getVideoControlsState(), androidx.compose.foundation.layout.f2.f(androidx.compose.foundation.layout.i3.w(g0Var.b(aVar2, aVar.g()), mediaDetailPageDimensions.getVideoControlsWidth()), 0.0f, mediaDetailPageDimensions.getVideoControlsOverlap(), 1, (Object) null), function22, function23, function36, mVar2, ((i49 >> 18) & 8064) | ((i41 << 12) & 57344), 0);
                            }
                            mVar2.q();
                            if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                                mVar2.s(1877354932);
                                if (z3) {
                                    mVar2.s(1877406020);
                                    eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                    mVar2.q();
                                } else {
                                    mVar2.s(1877852420);
                                    eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                    mVar2.q();
                                }
                                DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                                mVar2.q();
                            } else {
                                if (mediaDetailPageUiState.isChromeVisible()) {
                                    mVar2.s(1878292961);
                                    CtaButtonRowUiState ctaButtonRowState = mediaDetailPageUiState.getCtaButtonRowState();
                                    if (z3) {
                                        ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                                    } else {
                                        ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                                    }
                                    CtaButtonRowKt.CtaButtonRow(ctaButtonRowState, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                                } else {
                                    mVar2.s(1867457190);
                                }
                                mVar2.q();
                            }
                            mVar2.i();
                            mVar2.i();
                            if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                                mVar2.s(-1176664694);
                                int i51 = i43 << 6;
                                DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i51 & 896) | (i51 & 7168), 0);
                            } else {
                                mVar2.s(-1187974486);
                            }
                            mVar2.q();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            function33 = function44;
                            eVar3 = eVar5;
                            function35 = function51;
                            function28 = function45;
                        }
                        w3Var.a(function39);
                    }
                    mVar2 = mVarA3;
                    mVar2.n();
                    function22 = function5;
                    function23 = function6;
                    function24 = function9;
                    function25 = function10;
                    function26 = function12;
                    function27 = function13;
                    function28 = function14;
                    function29 = function15;
                    function30 = function16;
                    function31 = function17;
                    function32 = function18;
                    eVar3 = eVar2;
                    function33 = function19;
                    function34 = function20;
                    function35 = function21;
                    function36 = function7;
                    function37 = function8;
                    function38 = function11;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                            public final Object invoke(Object obj, Object obj2) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        };
                        w3Var = w3VarC;
                        w3Var.a(function39);
                    }
                }
                i30 = i28 | 24576;
                i32 = i4 & 32768;
                if (i32 != 0) {
                    i30 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (mVarA3.P(function12)) {
                        i33 = 131072;
                    } else {
                        i33 = 65536;
                    }
                    i30 |= i33;
                }
                i34 = i4 & 65536;
                if (i34 != 0) {
                    i30 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (mVarA3.P(function13)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i30 |= i35;
                }
                i36 = i4 & 131072;
                if (i36 != 0) {
                    i30 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (mVarA3.P(function14)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i30 |= i37;
                }
                i38 = i4 & 262144;
                if (i38 != 0) {
                    i30 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (mVarA3.P(function15)) {
                        i39 = 67108864;
                    } else {
                        i39 = 33554432;
                    }
                    i30 |= i39;
                }
                i40 = i4 & 524288;
                if (i40 == 0) {
                    i30 |= i15;
                } else if ((i2 & 805306368) == 0) {
                    if (mVarA3.P(function16)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i30 |= i15;
                }
                i41 = i30;
                i42 = i4 & 1048576;
                if (i42 != 0) {
                    i43 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (mVarA3.P(function17)) {
                        i44 = 4;
                    } else {
                        i44 = 2;
                    }
                    i43 = i3 | i44;
                } else {
                    i43 = i3;
                }
                i45 = i4 & 2097152;
                if (i45 != 0) {
                    i43 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (mVarA3.P(function18)) {
                        i46 = 32;
                    } else {
                        i46 = 16;
                    }
                    i43 |= i46;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (mVarA3.e(z, i5 & 1)) {
                    if (i48 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i6 != 0) {
                        objN17 = mVarA3.N();
                        if (objN17 == n1.m.a.a()) {
                            objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN17);
                        }
                        function19 = (Function0) objN17;
                    }
                    if (i8 != 0) {
                        objN16 = mVarA3.N();
                        if (objN16 == n1.m.a.a()) {
                            objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN16);
                        }
                        function20 = (Function0) objN16;
                    }
                    if (i10 != 0) {
                        objN15 = mVarA3.N();
                        if (objN15 == n1.m.a.a()) {
                            objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN15);
                        }
                        function40 = (Function0) objN15;
                    } else {
                        function40 = function21;
                    }
                    if (i12 != 0) {
                        objN14 = mVarA3.N();
                        if (objN14 == n1.m.a.a()) {
                            objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN14);
                        }
                        function22 = (Function0) objN14;
                    } else {
                        function22 = function5;
                    }
                    if (i14 != 0) {
                        objN13 = mVarA3.N();
                        if (objN13 == n1.m.a.a()) {
                            objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                                public final Object invoke(Object obj) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                                }
                            };
                            mVarA3.G(objN13);
                        }
                        function23 = (Function1) objN13;
                    } else {
                        function23 = function6;
                    }
                    if (i17 != 0) {
                        objN12 = mVarA3.N();
                        if (objN12 == n1.m.a.a()) {
                            objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                                public final Object invoke(Object obj) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                                }
                            };
                            mVarA3.G(objN12);
                        }
                        Function0<Unit> function410 = function19;
                        function36 = (Function1) objN12;
                        function41 = function410;
                    } else {
                        function41 = function19;
                        function36 = function7;
                    }
                    if (i20 != 0) {
                        objN11 = mVarA3.N();
                        if (objN11 == n1.m.a.a()) {
                            objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN11);
                        }
                        Function0<Unit> function411 = function20;
                        function37 = (Function0) objN11;
                        function42 = function411;
                    } else {
                        function42 = function20;
                        function37 = function8;
                    }
                    if (i23 != 0) {
                        objN10 = mVarA3.N();
                        if (objN10 == n1.m.a.a()) {
                            objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN10);
                        }
                        function24 = (Function0) objN10;
                    } else {
                        function24 = function9;
                    }
                    if (i26 != 0) {
                        objN9 = mVarA3.N();
                        if (objN9 == n1.m.a.a()) {
                            objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN9);
                        }
                        function25 = (Function0) objN9;
                    } else {
                        function25 = function10;
                    }
                    if (i29 != 0) {
                        objN8 = mVarA3.N();
                        if (objN8 == n1.m.a.a()) {
                            objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN8);
                        }
                        function38 = (Function0) objN8;
                    } else {
                        function38 = function11;
                    }
                    if (i32 != 0) {
                        objN7 = mVarA3.N();
                        if (objN7 == n1.m.a.a()) {
                            objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN7);
                        }
                        function26 = (Function0) objN7;
                    } else {
                        function26 = function12;
                    }
                    if (i34 != 0) {
                        objN6 = mVarA3.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        function27 = (Function0) objN6;
                        i47 = i42;
                    } else {
                        i47 = i42;
                        function27 = function13;
                    }
                    if (i36 != 0) {
                        objN5 = mVarA3.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        function43 = (Function0) objN5;
                    } else {
                        function43 = function14;
                    }
                    if (i38 != 0) {
                        objN4 = mVarA3.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        function29 = (Function0) objN4;
                    } else {
                        function29 = function15;
                    }
                    if (i40 != 0) {
                        objN3 = mVarA3.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        function30 = (Function0) objN3;
                    } else {
                        function30 = function16;
                    }
                    if (i47 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function31 = (Function0) objN2;
                    } else {
                        function31 = function17;
                    }
                    if (i45 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function32 = (Function0) objN;
                    } else {
                        function32 = function18;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
                    }
                    if (mediaDetailPageUiState.isLoading()) {
                        mVarA3.s(-1181879235);
                        LoaderKt.DisneyLoader(mVarA3, 0);
                        mVarA3.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        w3VarC2 = mVarA3.C();
                        if (w3VarC2 != null) {
                            return;
                        }
                        final Function0 function412 = function41;
                        final Function0 function413 = function42;
                        function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                            public final Object invoke(Object obj, Object obj2) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function412, function413, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        };
                        w3Var = w3VarC2;
                    } else {
                        function45 = function43;
                        mVarA3.s(-1187974486);
                        mVarA3.q();
                        final Function0 function52 = function42;
                        if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                            function44 = function41;
                            z2 = true;
                        } else {
                            function44 = function41;
                            z2 = false;
                        }
                        mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                        z3 = z2;
                        int i410 = i5;
                        final Function0 function53 = function40;
                        androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        aVar = b2.e.a;
                        x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF3 = mVarA3.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarD3);
                        z2.g.a aVar5 = z2.g.k0;
                        androidx.compose.ui.e eVar6 = eVar4;
                        function0A = aVar5.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z4.b(mVarA, d0VarI2, aVar5.e());
                        z4.b(mVarA, i0VarF3, aVar5.g());
                        function2B = aVar5.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE3, aVar5.f());
                        wVar = androidx.compose.foundation.layout.w.a;
                        if (z3) {
                            z4 = true;
                            eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                        } else {
                            z4 = true;
                            eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                        }
                        function34 = function52;
                        MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function52, function53, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                        mVar2 = mVarA3;
                        if (mediaDetailPageUiState.isChromeVisible()) {
                            mVar2.s(-975999407);
                            CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                        } else {
                            mVar2.s(-983948272);
                        }
                        mVar2.q();
                        if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                            mVar2.s(-975721337);
                            androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                            if (z3) {
                                eVarO = aVar.m();
                            } else {
                                eVarO = aVar.o();
                            }
                            eVarH = wVar.h(aVar6, eVarO);
                            if (z3) {
                                eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                            } else {
                                eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                            }
                            DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                        } else {
                            mVar2.s(-983948272);
                        }
                        mVar2.q();
                        aVar2 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarH4 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                        x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                        iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                        n1.i0 i0VarF4 = mVar2.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVar2, eVarH4);
                        function0A2 = aVar5.a();
                        if (mVar2.B() == null) {
                            n1.h.d();
                        }
                        mVar2.k();
                        if (mVar2.z()) {
                            mVar2.T(function0A2);
                        } else {
                            mVar2.g();
                        }
                        mVarA2 = z4.a(mVar2);
                        z4.b(mVarA2, d0VarA2, aVar5.e());
                        z4.b(mVarA2, i0VarF4, aVar5.g());
                        function2B2 = aVar5.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE4, aVar5.f());
                        g0Var = androidx.compose.foundation.layout.g0.a;
                        if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO) {
                            mVar2.s(1867457190);
                        } else {
                            mVar2.s(1867457190);
                        }
                        mVar2.q();
                        if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                            mVar2.s(1877354932);
                            if (z3) {
                                mVar2.s(1877406020);
                                eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                mVar2.q();
                            } else {
                                mVar2.s(1877852420);
                                eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                mVar2.q();
                            }
                            DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                            mVar2.q();
                        } else {
                            if (mediaDetailPageUiState.isChromeVisible()) {
                                mVar2.s(1878292961);
                                CtaButtonRowUiState ctaButtonRowState2 = mediaDetailPageUiState.getCtaButtonRowState();
                                if (z3) {
                                    ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                                } else {
                                    ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                                }
                                CtaButtonRowKt.CtaButtonRow(ctaButtonRowState2, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                            } else {
                                mVar2.s(1867457190);
                            }
                            mVar2.q();
                        }
                        mVar2.i();
                        mVar2.i();
                        if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                            mVar2.s(-1176664694);
                            int i52 = i43 << 6;
                            DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i52 & 896) | (i52 & 7168), 0);
                        } else {
                            mVar2.s(-1187974486);
                        }
                        mVar2.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function33 = function44;
                        eVar3 = eVar6;
                        function35 = function53;
                        function28 = function45;
                    }
                    w3Var.a(function39);
                }
                mVar2 = mVarA3;
                mVar2.n();
                function22 = function5;
                function23 = function6;
                function24 = function9;
                function25 = function10;
                function26 = function12;
                function27 = function13;
                function28 = function14;
                function29 = function15;
                function30 = function16;
                function31 = function17;
                function32 = function18;
                eVar3 = eVar2;
                function33 = function19;
                function34 = function20;
                function35 = function21;
                function36 = function7;
                function37 = function8;
                function38 = function11;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                        public final Object invoke(Object obj, Object obj2) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                    w3Var = w3VarC;
                    w3Var.a(function39);
                }
            }
            i5 |= 805306368;
            i17 = i4 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA3.P(function7)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i4 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (mVarA3.P(function8)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i4 & 4096;
            if (i23 != 0) {
                i24 = i22 | 384;
            } else if ((i2 & 384) == 0) {
                if (mVarA3.P(function9)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i4 & 8192;
            if (i26 != 0) {
                i28 = i24 | 3072;
            } else {
                i27 = i24;
                if ((i2 & 3072) == 0) {
                    i28 = i27 | (mVarA3.P(function10) ? 2048 : 1024);
                } else {
                    i28 = i27;
                }
            }
            i29 = i4 & 16384;
            if (i29 != 0) {
                i30 = i28;
                if ((i2 & 24576) == 0) {
                    if (mVarA3.P(function11)) {
                        i31 = 16384;
                    } else {
                        i31 = 8192;
                    }
                    i30 |= i31;
                }
                i32 = i4 & 32768;
                if (i32 != 0) {
                    i30 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (mVarA3.P(function12)) {
                        i33 = 131072;
                    } else {
                        i33 = 65536;
                    }
                    i30 |= i33;
                }
                i34 = i4 & 65536;
                if (i34 != 0) {
                    i30 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (mVarA3.P(function13)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i30 |= i35;
                }
                i36 = i4 & 131072;
                if (i36 != 0) {
                    i30 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (mVarA3.P(function14)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i30 |= i37;
                }
                i38 = i4 & 262144;
                if (i38 != 0) {
                    i30 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (mVarA3.P(function15)) {
                        i39 = 67108864;
                    } else {
                        i39 = 33554432;
                    }
                    i30 |= i39;
                }
                i40 = i4 & 524288;
                if (i40 == 0) {
                    i30 |= i15;
                } else if ((i2 & 805306368) == 0) {
                    if (mVarA3.P(function16)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i30 |= i15;
                }
                i41 = i30;
                i42 = i4 & 1048576;
                if (i42 != 0) {
                    i43 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (mVarA3.P(function17)) {
                        i44 = 4;
                    } else {
                        i44 = 2;
                    }
                    i43 = i3 | i44;
                } else {
                    i43 = i3;
                }
                i45 = i4 & 2097152;
                if (i45 != 0) {
                    i43 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (mVarA3.P(function18)) {
                        i46 = 32;
                    } else {
                        i46 = 16;
                    }
                    i43 |= i46;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (mVarA3.e(z, i5 & 1)) {
                    if (i48 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i6 != 0) {
                        objN17 = mVarA3.N();
                        if (objN17 == n1.m.a.a()) {
                            objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN17);
                        }
                        function19 = (Function0) objN17;
                    }
                    if (i8 != 0) {
                        objN16 = mVarA3.N();
                        if (objN16 == n1.m.a.a()) {
                            objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN16);
                        }
                        function20 = (Function0) objN16;
                    }
                    if (i10 != 0) {
                        objN15 = mVarA3.N();
                        if (objN15 == n1.m.a.a()) {
                            objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN15);
                        }
                        function40 = (Function0) objN15;
                    } else {
                        function40 = function21;
                    }
                    if (i12 != 0) {
                        objN14 = mVarA3.N();
                        if (objN14 == n1.m.a.a()) {
                            objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN14);
                        }
                        function22 = (Function0) objN14;
                    } else {
                        function22 = function5;
                    }
                    if (i14 != 0) {
                        objN13 = mVarA3.N();
                        if (objN13 == n1.m.a.a()) {
                            objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                                public final Object invoke(Object obj) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                                }
                            };
                            mVarA3.G(objN13);
                        }
                        function23 = (Function1) objN13;
                    } else {
                        function23 = function6;
                    }
                    if (i17 != 0) {
                        objN12 = mVarA3.N();
                        if (objN12 == n1.m.a.a()) {
                            objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                                public final Object invoke(Object obj) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                                }
                            };
                            mVarA3.G(objN12);
                        }
                        Function0<Unit> function414 = function19;
                        function36 = (Function1) objN12;
                        function41 = function414;
                    } else {
                        function41 = function19;
                        function36 = function7;
                    }
                    if (i20 != 0) {
                        objN11 = mVarA3.N();
                        if (objN11 == n1.m.a.a()) {
                            objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN11);
                        }
                        Function0<Unit> function415 = function20;
                        function37 = (Function0) objN11;
                        function42 = function415;
                    } else {
                        function42 = function20;
                        function37 = function8;
                    }
                    if (i23 != 0) {
                        objN10 = mVarA3.N();
                        if (objN10 == n1.m.a.a()) {
                            objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN10);
                        }
                        function24 = (Function0) objN10;
                    } else {
                        function24 = function9;
                    }
                    if (i26 != 0) {
                        objN9 = mVarA3.N();
                        if (objN9 == n1.m.a.a()) {
                            objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN9);
                        }
                        function25 = (Function0) objN9;
                    } else {
                        function25 = function10;
                    }
                    if (i29 != 0) {
                        objN8 = mVarA3.N();
                        if (objN8 == n1.m.a.a()) {
                            objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN8);
                        }
                        function38 = (Function0) objN8;
                    } else {
                        function38 = function11;
                    }
                    if (i32 != 0) {
                        objN7 = mVarA3.N();
                        if (objN7 == n1.m.a.a()) {
                            objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN7);
                        }
                        function26 = (Function0) objN7;
                    } else {
                        function26 = function12;
                    }
                    if (i34 != 0) {
                        objN6 = mVarA3.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        function27 = (Function0) objN6;
                        i47 = i42;
                    } else {
                        i47 = i42;
                        function27 = function13;
                    }
                    if (i36 != 0) {
                        objN5 = mVarA3.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        function43 = (Function0) objN5;
                    } else {
                        function43 = function14;
                    }
                    if (i38 != 0) {
                        objN4 = mVarA3.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        function29 = (Function0) objN4;
                    } else {
                        function29 = function15;
                    }
                    if (i40 != 0) {
                        objN3 = mVarA3.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        function30 = (Function0) objN3;
                    } else {
                        function30 = function16;
                    }
                    if (i47 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function31 = (Function0) objN2;
                    } else {
                        function31 = function17;
                    }
                    if (i45 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function32 = (Function0) objN;
                    } else {
                        function32 = function18;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
                    }
                    if (mediaDetailPageUiState.isLoading()) {
                        mVarA3.s(-1181879235);
                        LoaderKt.DisneyLoader(mVarA3, 0);
                        mVarA3.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        w3VarC2 = mVarA3.C();
                        if (w3VarC2 != null) {
                            return;
                        }
                        final Function0 function416 = function41;
                        final Function0 function417 = function42;
                        function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                            public final Object invoke(Object obj, Object obj2) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function416, function417, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        };
                        w3Var = w3VarC2;
                    } else {
                        function45 = function43;
                        mVarA3.s(-1187974486);
                        mVarA3.q();
                        final Function0 function54 = function42;
                        if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                            function44 = function41;
                            z2 = true;
                        } else {
                            function44 = function41;
                            z2 = false;
                        }
                        mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                        z3 = z2;
                        int i411 = i5;
                        final Function0 function55 = function40;
                        androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        aVar = b2.e.a;
                        x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF5 = mVarA3.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarD4);
                        z2.g.a aVar7 = z2.g.k0;
                        androidx.compose.ui.e eVar7 = eVar4;
                        function0A = aVar7.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z4.b(mVarA, d0VarI3, aVar7.e());
                        z4.b(mVarA, i0VarF5, aVar7.g());
                        function2B = aVar7.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE5, aVar7.f());
                        wVar = androidx.compose.foundation.layout.w.a;
                        if (z3) {
                            z4 = true;
                            eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                        } else {
                            z4 = true;
                            eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                        }
                        function34 = function54;
                        MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function54, function55, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                        mVar2 = mVarA3;
                        if (mediaDetailPageUiState.isChromeVisible()) {
                            mVar2.s(-975999407);
                            CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                        } else {
                            mVar2.s(-983948272);
                        }
                        mVar2.q();
                        if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                            mVar2.s(-975721337);
                            androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
                            if (z3) {
                                eVarO = aVar.m();
                            } else {
                                eVarO = aVar.o();
                            }
                            eVarH = wVar.h(aVar8, eVarO);
                            if (z3) {
                                eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                            } else {
                                eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                            }
                            DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                        } else {
                            mVar2.s(-983948272);
                        }
                        mVar2.q();
                        aVar2 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarH5 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                        x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                        iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                        n1.i0 i0VarF6 = mVar2.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVar2, eVarH5);
                        function0A2 = aVar7.a();
                        if (mVar2.B() == null) {
                            n1.h.d();
                        }
                        mVar2.k();
                        if (mVar2.z()) {
                            mVar2.T(function0A2);
                        } else {
                            mVar2.g();
                        }
                        mVarA2 = z4.a(mVar2);
                        z4.b(mVarA2, d0VarA3, aVar7.e());
                        z4.b(mVarA2, i0VarF6, aVar7.g());
                        function2B2 = aVar7.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE6, aVar7.f());
                        g0Var = androidx.compose.foundation.layout.g0.a;
                        if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO) {
                            mVar2.s(1867457190);
                        } else {
                            mVar2.s(1867457190);
                        }
                        mVar2.q();
                        if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                            mVar2.s(1877354932);
                            if (z3) {
                                mVar2.s(1877406020);
                                eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                mVar2.q();
                            } else {
                                mVar2.s(1877852420);
                                eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                mVar2.q();
                            }
                            DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                            mVar2.q();
                        } else {
                            if (mediaDetailPageUiState.isChromeVisible()) {
                                mVar2.s(1878292961);
                                CtaButtonRowUiState ctaButtonRowState3 = mediaDetailPageUiState.getCtaButtonRowState();
                                if (z3) {
                                    ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                                } else {
                                    ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                                }
                                CtaButtonRowKt.CtaButtonRow(ctaButtonRowState3, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                            } else {
                                mVar2.s(1867457190);
                            }
                            mVar2.q();
                        }
                        mVar2.i();
                        mVar2.i();
                        if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                            mVar2.s(-1176664694);
                            int i53 = i43 << 6;
                            DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i53 & 896) | (i53 & 7168), 0);
                        } else {
                            mVar2.s(-1187974486);
                        }
                        mVar2.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function33 = function44;
                        eVar3 = eVar7;
                        function35 = function55;
                        function28 = function45;
                    }
                    w3Var.a(function39);
                }
                mVar2 = mVarA3;
                mVar2.n();
                function22 = function5;
                function23 = function6;
                function24 = function9;
                function25 = function10;
                function26 = function12;
                function27 = function13;
                function28 = function14;
                function29 = function15;
                function30 = function16;
                function31 = function17;
                function32 = function18;
                eVar3 = eVar2;
                function33 = function19;
                function34 = function20;
                function35 = function21;
                function36 = function7;
                function37 = function8;
                function38 = function11;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                        public final Object invoke(Object obj, Object obj2) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                    w3Var = w3VarC;
                    w3Var.a(function39);
                }
            }
            i30 = i28 | 24576;
            i32 = i4 & 32768;
            if (i32 != 0) {
                i30 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (mVarA3.P(function12)) {
                    i33 = 131072;
                } else {
                    i33 = 65536;
                }
                i30 |= i33;
            }
            i34 = i4 & 65536;
            if (i34 != 0) {
                i30 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (mVarA3.P(function13)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i30 |= i35;
            }
            i36 = i4 & 131072;
            if (i36 != 0) {
                i30 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (mVarA3.P(function14)) {
                    i37 = 8388608;
                } else {
                    i37 = 4194304;
                }
                i30 |= i37;
            }
            i38 = i4 & 262144;
            if (i38 != 0) {
                i30 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (mVarA3.P(function15)) {
                    i39 = 67108864;
                } else {
                    i39 = 33554432;
                }
                i30 |= i39;
            }
            i40 = i4 & 524288;
            if (i40 == 0) {
                i30 |= i15;
            } else if ((i2 & 805306368) == 0) {
                if (mVarA3.P(function16)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i30 |= i15;
            }
            i41 = i30;
            i42 = i4 & 1048576;
            if (i42 != 0) {
                i43 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (mVarA3.P(function17)) {
                    i44 = 4;
                } else {
                    i44 = 2;
                }
                i43 = i3 | i44;
            } else {
                i43 = i3;
            }
            i45 = i4 & 2097152;
            if (i45 != 0) {
                i43 |= 48;
            } else if ((i3 & 48) == 0) {
                if (mVarA3.P(function18)) {
                    i46 = 32;
                } else {
                    i46 = 16;
                }
                i43 |= i46;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (mVarA3.e(z, i5 & 1)) {
                if (i48 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i6 != 0) {
                    objN17 = mVarA3.N();
                    if (objN17 == n1.m.a.a()) {
                        objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN17);
                    }
                    function19 = (Function0) objN17;
                }
                if (i8 != 0) {
                    objN16 = mVarA3.N();
                    if (objN16 == n1.m.a.a()) {
                        objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN16);
                    }
                    function20 = (Function0) objN16;
                }
                if (i10 != 0) {
                    objN15 = mVarA3.N();
                    if (objN15 == n1.m.a.a()) {
                        objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN15);
                    }
                    function40 = (Function0) objN15;
                } else {
                    function40 = function21;
                }
                if (i12 != 0) {
                    objN14 = mVarA3.N();
                    if (objN14 == n1.m.a.a()) {
                        objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN14);
                    }
                    function22 = (Function0) objN14;
                } else {
                    function22 = function5;
                }
                if (i14 != 0) {
                    objN13 = mVarA3.N();
                    if (objN13 == n1.m.a.a()) {
                        objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                            public final Object invoke(Object obj) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                            }
                        };
                        mVarA3.G(objN13);
                    }
                    function23 = (Function1) objN13;
                } else {
                    function23 = function6;
                }
                if (i17 != 0) {
                    objN12 = mVarA3.N();
                    if (objN12 == n1.m.a.a()) {
                        objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                            public final Object invoke(Object obj) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                            }
                        };
                        mVarA3.G(objN12);
                    }
                    Function0<Unit> function418 = function19;
                    function36 = (Function1) objN12;
                    function41 = function418;
                } else {
                    function41 = function19;
                    function36 = function7;
                }
                if (i20 != 0) {
                    objN11 = mVarA3.N();
                    if (objN11 == n1.m.a.a()) {
                        objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN11);
                    }
                    Function0<Unit> function419 = function20;
                    function37 = (Function0) objN11;
                    function42 = function419;
                } else {
                    function42 = function20;
                    function37 = function8;
                }
                if (i23 != 0) {
                    objN10 = mVarA3.N();
                    if (objN10 == n1.m.a.a()) {
                        objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN10);
                    }
                    function24 = (Function0) objN10;
                } else {
                    function24 = function9;
                }
                if (i26 != 0) {
                    objN9 = mVarA3.N();
                    if (objN9 == n1.m.a.a()) {
                        objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN9);
                    }
                    function25 = (Function0) objN9;
                } else {
                    function25 = function10;
                }
                if (i29 != 0) {
                    objN8 = mVarA3.N();
                    if (objN8 == n1.m.a.a()) {
                        objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN8);
                    }
                    function38 = (Function0) objN8;
                } else {
                    function38 = function11;
                }
                if (i32 != 0) {
                    objN7 = mVarA3.N();
                    if (objN7 == n1.m.a.a()) {
                        objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    function26 = (Function0) objN7;
                } else {
                    function26 = function12;
                }
                if (i34 != 0) {
                    objN6 = mVarA3.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    function27 = (Function0) objN6;
                    i47 = i42;
                } else {
                    i47 = i42;
                    function27 = function13;
                }
                if (i36 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function43 = (Function0) objN5;
                } else {
                    function43 = function14;
                }
                if (i38 != 0) {
                    objN4 = mVarA3.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    function29 = (Function0) objN4;
                } else {
                    function29 = function15;
                }
                if (i40 != 0) {
                    objN3 = mVarA3.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    function30 = (Function0) objN3;
                } else {
                    function30 = function16;
                }
                if (i47 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function31 = (Function0) objN2;
                } else {
                    function31 = function17;
                }
                if (i45 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function32 = (Function0) objN;
                } else {
                    function32 = function18;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
                }
                if (mediaDetailPageUiState.isLoading()) {
                    mVarA3.s(-1181879235);
                    LoaderKt.DisneyLoader(mVarA3, 0);
                    mVarA3.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    w3VarC2 = mVarA3.C();
                    if (w3VarC2 != null) {
                        return;
                    }
                    final Function0 function4110 = function41;
                    final Function0 function4111 = function42;
                    function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                        public final Object invoke(Object obj, Object obj2) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function4110, function4111, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                    w3Var = w3VarC2;
                } else {
                    function45 = function43;
                    mVarA3.s(-1187974486);
                    mVarA3.q();
                    final Function0 function56 = function42;
                    if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                        function44 = function41;
                        z2 = true;
                    } else {
                        function44 = function41;
                        z2 = false;
                    }
                    mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                    z3 = z2;
                    int i412 = i5;
                    final Function0 function57 = function40;
                    androidx.compose.ui.e eVarD5 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    aVar = b2.e.a;
                    x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF7 = mVarA3.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarD5);
                    z2.g.a aVar9 = z2.g.k0;
                    androidx.compose.ui.e eVar8 = eVar4;
                    function0A = aVar9.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI4, aVar9.e());
                    z4.b(mVarA, i0VarF7, aVar9.g());
                    function2B = aVar9.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar9.f());
                    wVar = androidx.compose.foundation.layout.w.a;
                    if (z3) {
                        z4 = true;
                        eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                    } else {
                        z4 = true;
                        eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    }
                    function34 = function56;
                    MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function56, function57, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                    mVar2 = mVarA3;
                    if (mediaDetailPageUiState.isChromeVisible()) {
                        mVar2.s(-975999407);
                        CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                    } else {
                        mVar2.s(-983948272);
                    }
                    mVar2.q();
                    if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                        mVar2.s(-975721337);
                        androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
                        if (z3) {
                            eVarO = aVar.m();
                        } else {
                            eVarO = aVar.o();
                        }
                        eVarH = wVar.h(aVar10, eVarO);
                        if (z3) {
                            eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                        } else {
                            eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                        }
                        DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                    } else {
                        mVar2.s(-983948272);
                    }
                    mVar2.q();
                    aVar2 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH6 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                    x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                    iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                    n1.i0 i0VarF8 = mVar2.f();
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVar2, eVarH6);
                    function0A2 = aVar9.a();
                    if (mVar2.B() == null) {
                        n1.h.d();
                    }
                    mVar2.k();
                    if (mVar2.z()) {
                        mVar2.T(function0A2);
                    } else {
                        mVar2.g();
                    }
                    mVarA2 = z4.a(mVar2);
                    z4.b(mVarA2, d0VarA4, aVar9.e());
                    z4.b(mVarA2, i0VarF8, aVar9.g());
                    function2B2 = aVar9.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE8, aVar9.f());
                    g0Var = androidx.compose.foundation.layout.g0.a;
                    if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO) {
                        mVar2.s(1867457190);
                    } else {
                        mVar2.s(1867457190);
                    }
                    mVar2.q();
                    if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                        mVar2.s(1877354932);
                        if (z3) {
                            mVar2.s(1877406020);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVar2.q();
                        } else {
                            mVar2.s(1877852420);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVar2.q();
                        }
                        DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                        mVar2.q();
                    } else {
                        if (mediaDetailPageUiState.isChromeVisible()) {
                            mVar2.s(1878292961);
                            CtaButtonRowUiState ctaButtonRowState4 = mediaDetailPageUiState.getCtaButtonRowState();
                            if (z3) {
                                ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                            } else {
                                ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                            }
                            CtaButtonRowKt.CtaButtonRow(ctaButtonRowState4, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                        } else {
                            mVar2.s(1867457190);
                        }
                        mVar2.q();
                    }
                    mVar2.i();
                    mVar2.i();
                    if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                        mVar2.s(-1176664694);
                        int i54 = i43 << 6;
                        DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i54 & 896) | (i54 & 7168), 0);
                    } else {
                        mVar2.s(-1187974486);
                    }
                    mVar2.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function33 = function44;
                    eVar3 = eVar8;
                    function35 = function57;
                    function28 = function45;
                }
                w3Var.a(function39);
            }
            mVar2 = mVarA3;
            mVar2.n();
            function22 = function5;
            function23 = function6;
            function24 = function9;
            function25 = function10;
            function26 = function12;
            function27 = function13;
            function28 = function14;
            function29 = function15;
            function30 = function16;
            function31 = function17;
            function32 = function18;
            eVar3 = eVar2;
            function33 = function19;
            function34 = function20;
            function35 = function21;
            function36 = function7;
            function37 = function8;
            function38 = function11;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                    public final Object invoke(Object obj, Object obj2) {
                        return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3Var = w3VarC;
                w3Var.a(function39);
            }
        }
        i5 |= 24576;
        eVar2 = eVar;
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= 196608;
            function19 = function0;
        } else {
            function19 = function0;
            if ((i & 196608) == 0) {
                if (mVarA3.P(function19)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
            function20 = function1;
        } else {
            function20 = function1;
            if ((i & 1572864) == 0) {
                if (mVarA3.P(function20)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
            function21 = function4;
        } else {
            function21 = function4;
            if ((i & 12582912) == 0) {
                if (mVarA3.P(function21)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (mVarA3.P(function5)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        i14 = i4 & 512;
        i15 = 805306368;
        if (i14 != 0) {
            if ((i & 805306368) == 0) {
                if (mVarA3.P(function6)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i5 |= i16;
            }
            i17 = i4 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (mVarA3.P(function7)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i4 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (mVarA3.P(function8)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i4 & 4096;
            if (i23 != 0) {
                i24 = i22 | 384;
            } else if ((i2 & 384) == 0) {
                if (mVarA3.P(function9)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i4 & 8192;
            if (i26 != 0) {
                i28 = i24 | 3072;
            } else {
                i27 = i24;
                if ((i2 & 3072) == 0) {
                    i28 = i27 | (mVarA3.P(function10) ? 2048 : 1024);
                } else {
                    i28 = i27;
                }
            }
            i29 = i4 & 16384;
            if (i29 != 0) {
                i30 = i28;
                if ((i2 & 24576) == 0) {
                    if (mVarA3.P(function11)) {
                        i31 = 16384;
                    } else {
                        i31 = 8192;
                    }
                    i30 |= i31;
                }
                i32 = i4 & 32768;
                if (i32 != 0) {
                    i30 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (mVarA3.P(function12)) {
                        i33 = 131072;
                    } else {
                        i33 = 65536;
                    }
                    i30 |= i33;
                }
                i34 = i4 & 65536;
                if (i34 != 0) {
                    i30 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (mVarA3.P(function13)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i30 |= i35;
                }
                i36 = i4 & 131072;
                if (i36 != 0) {
                    i30 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (mVarA3.P(function14)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i30 |= i37;
                }
                i38 = i4 & 262144;
                if (i38 != 0) {
                    i30 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (mVarA3.P(function15)) {
                        i39 = 67108864;
                    } else {
                        i39 = 33554432;
                    }
                    i30 |= i39;
                }
                i40 = i4 & 524288;
                if (i40 == 0) {
                    i30 |= i15;
                } else if ((i2 & 805306368) == 0) {
                    if (mVarA3.P(function16)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i30 |= i15;
                }
                i41 = i30;
                i42 = i4 & 1048576;
                if (i42 != 0) {
                    i43 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (mVarA3.P(function17)) {
                        i44 = 4;
                    } else {
                        i44 = 2;
                    }
                    i43 = i3 | i44;
                } else {
                    i43 = i3;
                }
                i45 = i4 & 2097152;
                if (i45 != 0) {
                    i43 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (mVarA3.P(function18)) {
                        i46 = 32;
                    } else {
                        i46 = 16;
                    }
                    i43 |= i46;
                }
                if ((i5 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (mVarA3.e(z, i5 & 1)) {
                    if (i48 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i6 != 0) {
                        objN17 = mVarA3.N();
                        if (objN17 == n1.m.a.a()) {
                            objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN17);
                        }
                        function19 = (Function0) objN17;
                    }
                    if (i8 != 0) {
                        objN16 = mVarA3.N();
                        if (objN16 == n1.m.a.a()) {
                            objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN16);
                        }
                        function20 = (Function0) objN16;
                    }
                    if (i10 != 0) {
                        objN15 = mVarA3.N();
                        if (objN15 == n1.m.a.a()) {
                            objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN15);
                        }
                        function40 = (Function0) objN15;
                    } else {
                        function40 = function21;
                    }
                    if (i12 != 0) {
                        objN14 = mVarA3.N();
                        if (objN14 == n1.m.a.a()) {
                            objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN14);
                        }
                        function22 = (Function0) objN14;
                    } else {
                        function22 = function5;
                    }
                    if (i14 != 0) {
                        objN13 = mVarA3.N();
                        if (objN13 == n1.m.a.a()) {
                            objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                                public final Object invoke(Object obj) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                                }
                            };
                            mVarA3.G(objN13);
                        }
                        function23 = (Function1) objN13;
                    } else {
                        function23 = function6;
                    }
                    if (i17 != 0) {
                        objN12 = mVarA3.N();
                        if (objN12 == n1.m.a.a()) {
                            objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                                public final Object invoke(Object obj) {
                                    return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                                }
                            };
                            mVarA3.G(objN12);
                        }
                        Function0<Unit> function4112 = function19;
                        function36 = (Function1) objN12;
                        function41 = function4112;
                    } else {
                        function41 = function19;
                        function36 = function7;
                    }
                    if (i20 != 0) {
                        objN11 = mVarA3.N();
                        if (objN11 == n1.m.a.a()) {
                            objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN11);
                        }
                        Function0<Unit> function4113 = function20;
                        function37 = (Function0) objN11;
                        function42 = function4113;
                    } else {
                        function42 = function20;
                        function37 = function8;
                    }
                    if (i23 != 0) {
                        objN10 = mVarA3.N();
                        if (objN10 == n1.m.a.a()) {
                            objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN10);
                        }
                        function24 = (Function0) objN10;
                    } else {
                        function24 = function9;
                    }
                    if (i26 != 0) {
                        objN9 = mVarA3.N();
                        if (objN9 == n1.m.a.a()) {
                            objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN9);
                        }
                        function25 = (Function0) objN9;
                    } else {
                        function25 = function10;
                    }
                    if (i29 != 0) {
                        objN8 = mVarA3.N();
                        if (objN8 == n1.m.a.a()) {
                            objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN8);
                        }
                        function38 = (Function0) objN8;
                    } else {
                        function38 = function11;
                    }
                    if (i32 != 0) {
                        objN7 = mVarA3.N();
                        if (objN7 == n1.m.a.a()) {
                            objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN7);
                        }
                        function26 = (Function0) objN7;
                    } else {
                        function26 = function12;
                    }
                    if (i34 != 0) {
                        objN6 = mVarA3.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        function27 = (Function0) objN6;
                        i47 = i42;
                    } else {
                        i47 = i42;
                        function27 = function13;
                    }
                    if (i36 != 0) {
                        objN5 = mVarA3.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        function43 = (Function0) objN5;
                    } else {
                        function43 = function14;
                    }
                    if (i38 != 0) {
                        objN4 = mVarA3.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        function29 = (Function0) objN4;
                    } else {
                        function29 = function15;
                    }
                    if (i40 != 0) {
                        objN3 = mVarA3.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        function30 = (Function0) objN3;
                    } else {
                        function30 = function16;
                    }
                    if (i47 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function31 = (Function0) objN2;
                    } else {
                        function31 = function17;
                    }
                    if (i45 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function32 = (Function0) objN;
                    } else {
                        function32 = function18;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
                    }
                    if (mediaDetailPageUiState.isLoading()) {
                        mVarA3.s(-1181879235);
                        LoaderKt.DisneyLoader(mVarA3, 0);
                        mVarA3.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        w3VarC2 = mVarA3.C();
                        if (w3VarC2 != null) {
                            return;
                        }
                        final Function0 function4114 = function41;
                        final Function0 function4115 = function42;
                        function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                            public final Object invoke(Object obj, Object obj2) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function4114, function4115, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        };
                        w3Var = w3VarC2;
                    } else {
                        function45 = function43;
                        mVarA3.s(-1187974486);
                        mVarA3.q();
                        final Function0 function58 = function42;
                        if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                            function44 = function41;
                            z2 = true;
                        } else {
                            function44 = function41;
                            z2 = false;
                        }
                        mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                        z3 = z2;
                        int i413 = i5;
                        final Function0 function59 = function40;
                        androidx.compose.ui.e eVarD6 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        aVar = b2.e.a;
                        x2.d0 d0VarI5 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF9 = mVarA3.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarD6);
                        z2.g.a aVar11 = z2.g.k0;
                        androidx.compose.ui.e eVar9 = eVar4;
                        function0A = aVar11.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z4.b(mVarA, d0VarI5, aVar11.e());
                        z4.b(mVarA, i0VarF9, aVar11.g());
                        function2B = aVar11.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE9, aVar11.f());
                        wVar = androidx.compose.foundation.layout.w.a;
                        if (z3) {
                            z4 = true;
                            eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                        } else {
                            z4 = true;
                            eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                        }
                        function34 = function58;
                        MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function58, function59, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                        mVar2 = mVarA3;
                        if (mediaDetailPageUiState.isChromeVisible()) {
                            mVar2.s(-975999407);
                            CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                        } else {
                            mVar2.s(-983948272);
                        }
                        mVar2.q();
                        if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                            mVar2.s(-975721337);
                            androidx.compose.ui.e.a aVar12 = androidx.compose.ui.e.a;
                            if (z3) {
                                eVarO = aVar.m();
                            } else {
                                eVarO = aVar.o();
                            }
                            eVarH = wVar.h(aVar12, eVarO);
                            if (z3) {
                                eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                            } else {
                                eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                            }
                            DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                        } else {
                            mVar2.s(-983948272);
                        }
                        mVar2.q();
                        aVar2 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarH7 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                        x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                        iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                        n1.i0 i0VarF10 = mVar2.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVar2, eVarH7);
                        function0A2 = aVar11.a();
                        if (mVar2.B() == null) {
                            n1.h.d();
                        }
                        mVar2.k();
                        if (mVar2.z()) {
                            mVar2.T(function0A2);
                        } else {
                            mVar2.g();
                        }
                        mVarA2 = z4.a(mVar2);
                        z4.b(mVarA2, d0VarA5, aVar11.e());
                        z4.b(mVarA2, i0VarF10, aVar11.g());
                        function2B2 = aVar11.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE10, aVar11.f());
                        g0Var = androidx.compose.foundation.layout.g0.a;
                        if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO) {
                            mVar2.s(1867457190);
                        } else {
                            mVar2.s(1867457190);
                        }
                        mVar2.q();
                        if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                            mVar2.s(1877354932);
                            if (z3) {
                                mVar2.s(1877406020);
                                eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                mVar2.q();
                            } else {
                                mVar2.s(1877852420);
                                eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                mVar2.q();
                            }
                            DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                            mVar2.q();
                        } else {
                            if (mediaDetailPageUiState.isChromeVisible()) {
                                mVar2.s(1878292961);
                                CtaButtonRowUiState ctaButtonRowState5 = mediaDetailPageUiState.getCtaButtonRowState();
                                if (z3) {
                                    ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                                } else {
                                    ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                                }
                                CtaButtonRowKt.CtaButtonRow(ctaButtonRowState5, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                            } else {
                                mVar2.s(1867457190);
                            }
                            mVar2.q();
                        }
                        mVar2.i();
                        mVar2.i();
                        if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                            mVar2.s(-1176664694);
                            int i55 = i43 << 6;
                            DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i55 & 896) | (i55 & 7168), 0);
                        } else {
                            mVar2.s(-1187974486);
                        }
                        mVar2.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function33 = function44;
                        eVar3 = eVar9;
                        function35 = function59;
                        function28 = function45;
                    }
                    w3Var.a(function39);
                }
                mVar2 = mVarA3;
                mVar2.n();
                function22 = function5;
                function23 = function6;
                function24 = function9;
                function25 = function10;
                function26 = function12;
                function27 = function13;
                function28 = function14;
                function29 = function15;
                function30 = function16;
                function31 = function17;
                function32 = function18;
                eVar3 = eVar2;
                function33 = function19;
                function34 = function20;
                function35 = function21;
                function36 = function7;
                function37 = function8;
                function38 = function11;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                        public final Object invoke(Object obj, Object obj2) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                    w3Var = w3VarC;
                    w3Var.a(function39);
                }
            }
            i30 = i28 | 24576;
            i32 = i4 & 32768;
            if (i32 != 0) {
                i30 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (mVarA3.P(function12)) {
                    i33 = 131072;
                } else {
                    i33 = 65536;
                }
                i30 |= i33;
            }
            i34 = i4 & 65536;
            if (i34 != 0) {
                i30 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (mVarA3.P(function13)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i30 |= i35;
            }
            i36 = i4 & 131072;
            if (i36 != 0) {
                i30 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (mVarA3.P(function14)) {
                    i37 = 8388608;
                } else {
                    i37 = 4194304;
                }
                i30 |= i37;
            }
            i38 = i4 & 262144;
            if (i38 != 0) {
                i30 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (mVarA3.P(function15)) {
                    i39 = 67108864;
                } else {
                    i39 = 33554432;
                }
                i30 |= i39;
            }
            i40 = i4 & 524288;
            if (i40 == 0) {
                i30 |= i15;
            } else if ((i2 & 805306368) == 0) {
                if (mVarA3.P(function16)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i30 |= i15;
            }
            i41 = i30;
            i42 = i4 & 1048576;
            if (i42 != 0) {
                i43 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (mVarA3.P(function17)) {
                    i44 = 4;
                } else {
                    i44 = 2;
                }
                i43 = i3 | i44;
            } else {
                i43 = i3;
            }
            i45 = i4 & 2097152;
            if (i45 != 0) {
                i43 |= 48;
            } else if ((i3 & 48) == 0) {
                if (mVarA3.P(function18)) {
                    i46 = 32;
                } else {
                    i46 = 16;
                }
                i43 |= i46;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (mVarA3.e(z, i5 & 1)) {
                if (i48 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i6 != 0) {
                    objN17 = mVarA3.N();
                    if (objN17 == n1.m.a.a()) {
                        objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN17);
                    }
                    function19 = (Function0) objN17;
                }
                if (i8 != 0) {
                    objN16 = mVarA3.N();
                    if (objN16 == n1.m.a.a()) {
                        objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN16);
                    }
                    function20 = (Function0) objN16;
                }
                if (i10 != 0) {
                    objN15 = mVarA3.N();
                    if (objN15 == n1.m.a.a()) {
                        objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN15);
                    }
                    function40 = (Function0) objN15;
                } else {
                    function40 = function21;
                }
                if (i12 != 0) {
                    objN14 = mVarA3.N();
                    if (objN14 == n1.m.a.a()) {
                        objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN14);
                    }
                    function22 = (Function0) objN14;
                } else {
                    function22 = function5;
                }
                if (i14 != 0) {
                    objN13 = mVarA3.N();
                    if (objN13 == n1.m.a.a()) {
                        objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                            public final Object invoke(Object obj) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                            }
                        };
                        mVarA3.G(objN13);
                    }
                    function23 = (Function1) objN13;
                } else {
                    function23 = function6;
                }
                if (i17 != 0) {
                    objN12 = mVarA3.N();
                    if (objN12 == n1.m.a.a()) {
                        objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                            public final Object invoke(Object obj) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                            }
                        };
                        mVarA3.G(objN12);
                    }
                    Function0<Unit> function4116 = function19;
                    function36 = (Function1) objN12;
                    function41 = function4116;
                } else {
                    function41 = function19;
                    function36 = function7;
                }
                if (i20 != 0) {
                    objN11 = mVarA3.N();
                    if (objN11 == n1.m.a.a()) {
                        objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN11);
                    }
                    Function0<Unit> function4117 = function20;
                    function37 = (Function0) objN11;
                    function42 = function4117;
                } else {
                    function42 = function20;
                    function37 = function8;
                }
                if (i23 != 0) {
                    objN10 = mVarA3.N();
                    if (objN10 == n1.m.a.a()) {
                        objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN10);
                    }
                    function24 = (Function0) objN10;
                } else {
                    function24 = function9;
                }
                if (i26 != 0) {
                    objN9 = mVarA3.N();
                    if (objN9 == n1.m.a.a()) {
                        objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN9);
                    }
                    function25 = (Function0) objN9;
                } else {
                    function25 = function10;
                }
                if (i29 != 0) {
                    objN8 = mVarA3.N();
                    if (objN8 == n1.m.a.a()) {
                        objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN8);
                    }
                    function38 = (Function0) objN8;
                } else {
                    function38 = function11;
                }
                if (i32 != 0) {
                    objN7 = mVarA3.N();
                    if (objN7 == n1.m.a.a()) {
                        objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    function26 = (Function0) objN7;
                } else {
                    function26 = function12;
                }
                if (i34 != 0) {
                    objN6 = mVarA3.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    function27 = (Function0) objN6;
                    i47 = i42;
                } else {
                    i47 = i42;
                    function27 = function13;
                }
                if (i36 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function43 = (Function0) objN5;
                } else {
                    function43 = function14;
                }
                if (i38 != 0) {
                    objN4 = mVarA3.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    function29 = (Function0) objN4;
                } else {
                    function29 = function15;
                }
                if (i40 != 0) {
                    objN3 = mVarA3.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    function30 = (Function0) objN3;
                } else {
                    function30 = function16;
                }
                if (i47 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function31 = (Function0) objN2;
                } else {
                    function31 = function17;
                }
                if (i45 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function32 = (Function0) objN;
                } else {
                    function32 = function18;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
                }
                if (mediaDetailPageUiState.isLoading()) {
                    mVarA3.s(-1181879235);
                    LoaderKt.DisneyLoader(mVarA3, 0);
                    mVarA3.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    w3VarC2 = mVarA3.C();
                    if (w3VarC2 != null) {
                        return;
                    }
                    final Function0 function4118 = function41;
                    final Function0 function4119 = function42;
                    function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                        public final Object invoke(Object obj, Object obj2) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function4118, function4119, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                    w3Var = w3VarC2;
                } else {
                    function45 = function43;
                    mVarA3.s(-1187974486);
                    mVarA3.q();
                    final Function0 function510 = function42;
                    if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                        function44 = function41;
                        z2 = true;
                    } else {
                        function44 = function41;
                        z2 = false;
                    }
                    mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                    z3 = z2;
                    int i414 = i5;
                    final Function0 function511 = function40;
                    androidx.compose.ui.e eVarD7 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    aVar = b2.e.a;
                    x2.d0 d0VarI6 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF11 = mVarA3.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA3, eVarD7);
                    z2.g.a aVar13 = z2.g.k0;
                    androidx.compose.ui.e eVar10 = eVar4;
                    function0A = aVar13.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI6, aVar13.e());
                    z4.b(mVarA, i0VarF11, aVar13.g());
                    function2B = aVar13.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE11, aVar13.f());
                    wVar = androidx.compose.foundation.layout.w.a;
                    if (z3) {
                        z4 = true;
                        eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                    } else {
                        z4 = true;
                        eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    }
                    function34 = function510;
                    MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function510, function511, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                    mVar2 = mVarA3;
                    if (mediaDetailPageUiState.isChromeVisible()) {
                        mVar2.s(-975999407);
                        CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                    } else {
                        mVar2.s(-983948272);
                    }
                    mVar2.q();
                    if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                        mVar2.s(-975721337);
                        androidx.compose.ui.e.a aVar14 = androidx.compose.ui.e.a;
                        if (z3) {
                            eVarO = aVar.m();
                        } else {
                            eVarO = aVar.o();
                        }
                        eVarH = wVar.h(aVar14, eVarO);
                        if (z3) {
                            eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                        } else {
                            eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                        }
                        DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                    } else {
                        mVar2.s(-983948272);
                    }
                    mVar2.q();
                    aVar2 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH8 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                    x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                    iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                    n1.i0 i0VarF12 = mVar2.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVar2, eVarH8);
                    function0A2 = aVar13.a();
                    if (mVar2.B() == null) {
                        n1.h.d();
                    }
                    mVar2.k();
                    if (mVar2.z()) {
                        mVar2.T(function0A2);
                    } else {
                        mVar2.g();
                    }
                    mVarA2 = z4.a(mVar2);
                    z4.b(mVarA2, d0VarA6, aVar13.e());
                    z4.b(mVarA2, i0VarF12, aVar13.g());
                    function2B2 = aVar13.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE12, aVar13.f());
                    g0Var = androidx.compose.foundation.layout.g0.a;
                    if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO) {
                        mVar2.s(1867457190);
                    } else {
                        mVar2.s(1867457190);
                    }
                    mVar2.q();
                    if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                        mVar2.s(1877354932);
                        if (z3) {
                            mVar2.s(1877406020);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVar2.q();
                        } else {
                            mVar2.s(1877852420);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVar2.q();
                        }
                        DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                        mVar2.q();
                    } else {
                        if (mediaDetailPageUiState.isChromeVisible()) {
                            mVar2.s(1878292961);
                            CtaButtonRowUiState ctaButtonRowState6 = mediaDetailPageUiState.getCtaButtonRowState();
                            if (z3) {
                                ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                            } else {
                                ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                            }
                            CtaButtonRowKt.CtaButtonRow(ctaButtonRowState6, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                        } else {
                            mVar2.s(1867457190);
                        }
                        mVar2.q();
                    }
                    mVar2.i();
                    mVar2.i();
                    if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                        mVar2.s(-1176664694);
                        int i56 = i43 << 6;
                        DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i56 & 896) | (i56 & 7168), 0);
                    } else {
                        mVar2.s(-1187974486);
                    }
                    mVar2.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function33 = function44;
                    eVar3 = eVar10;
                    function35 = function511;
                    function28 = function45;
                }
                w3Var.a(function39);
            }
            mVar2 = mVarA3;
            mVar2.n();
            function22 = function5;
            function23 = function6;
            function24 = function9;
            function25 = function10;
            function26 = function12;
            function27 = function13;
            function28 = function14;
            function29 = function15;
            function30 = function16;
            function31 = function17;
            function32 = function18;
            eVar3 = eVar2;
            function33 = function19;
            function34 = function20;
            function35 = function21;
            function36 = function7;
            function37 = function8;
            function38 = function11;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                    public final Object invoke(Object obj, Object obj2) {
                        return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3Var = w3VarC;
                w3Var.a(function39);
            }
        }
        i5 |= 805306368;
        i17 = i4 & 1024;
        if (i17 != 0) {
            i18 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (mVarA3.P(function7)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i2 | i19;
        } else {
            i18 = i2;
        }
        i20 = i4 & 2048;
        if (i20 != 0) {
            i18 |= 48;
        } else if ((i2 & 48) != 0) {
            if (mVarA3.P(function8)) {
                i21 = 32;
            } else {
                i21 = 16;
            }
            i18 |= i21;
        }
        i22 = i18;
        i23 = i4 & 4096;
        if (i23 != 0) {
            i24 = i22 | 384;
        } else if ((i2 & 384) == 0) {
            if (mVarA3.P(function9)) {
                i25 = 256;
            } else {
                i25 = 128;
            }
            i24 = i22 | i25;
        } else {
            i24 = i22;
        }
        i26 = i4 & 8192;
        if (i26 != 0) {
            i28 = i24 | 3072;
        } else {
            i27 = i24;
            if ((i2 & 3072) == 0) {
                i28 = i27 | (mVarA3.P(function10) ? 2048 : 1024);
            } else {
                i28 = i27;
            }
        }
        i29 = i4 & 16384;
        if (i29 != 0) {
            i30 = i28;
            if ((i2 & 24576) == 0) {
                if (mVarA3.P(function11)) {
                    i31 = 16384;
                } else {
                    i31 = 8192;
                }
                i30 |= i31;
            }
            i32 = i4 & 32768;
            if (i32 != 0) {
                i30 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (mVarA3.P(function12)) {
                    i33 = 131072;
                } else {
                    i33 = 65536;
                }
                i30 |= i33;
            }
            i34 = i4 & 65536;
            if (i34 != 0) {
                i30 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (mVarA3.P(function13)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i30 |= i35;
            }
            i36 = i4 & 131072;
            if (i36 != 0) {
                i30 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (mVarA3.P(function14)) {
                    i37 = 8388608;
                } else {
                    i37 = 4194304;
                }
                i30 |= i37;
            }
            i38 = i4 & 262144;
            if (i38 != 0) {
                i30 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (mVarA3.P(function15)) {
                    i39 = 67108864;
                } else {
                    i39 = 33554432;
                }
                i30 |= i39;
            }
            i40 = i4 & 524288;
            if (i40 == 0) {
                i30 |= i15;
            } else if ((i2 & 805306368) == 0) {
                if (mVarA3.P(function16)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i30 |= i15;
            }
            i41 = i30;
            i42 = i4 & 1048576;
            if (i42 != 0) {
                i43 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (mVarA3.P(function17)) {
                    i44 = 4;
                } else {
                    i44 = 2;
                }
                i43 = i3 | i44;
            } else {
                i43 = i3;
            }
            i45 = i4 & 2097152;
            if (i45 != 0) {
                i43 |= 48;
            } else if ((i3 & 48) == 0) {
                if (mVarA3.P(function18)) {
                    i46 = 32;
                } else {
                    i46 = 16;
                }
                i43 |= i46;
            }
            if ((i5 & 306783379) != 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (mVarA3.e(z, i5 & 1)) {
                if (i48 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i6 != 0) {
                    objN17 = mVarA3.N();
                    if (objN17 == n1.m.a.a()) {
                        objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN17);
                    }
                    function19 = (Function0) objN17;
                }
                if (i8 != 0) {
                    objN16 = mVarA3.N();
                    if (objN16 == n1.m.a.a()) {
                        objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN16);
                    }
                    function20 = (Function0) objN16;
                }
                if (i10 != 0) {
                    objN15 = mVarA3.N();
                    if (objN15 == n1.m.a.a()) {
                        objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN15);
                    }
                    function40 = (Function0) objN15;
                } else {
                    function40 = function21;
                }
                if (i12 != 0) {
                    objN14 = mVarA3.N();
                    if (objN14 == n1.m.a.a()) {
                        objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN14);
                    }
                    function22 = (Function0) objN14;
                } else {
                    function22 = function5;
                }
                if (i14 != 0) {
                    objN13 = mVarA3.N();
                    if (objN13 == n1.m.a.a()) {
                        objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                            public final Object invoke(Object obj) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                            }
                        };
                        mVarA3.G(objN13);
                    }
                    function23 = (Function1) objN13;
                } else {
                    function23 = function6;
                }
                if (i17 != 0) {
                    objN12 = mVarA3.N();
                    if (objN12 == n1.m.a.a()) {
                        objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                            public final Object invoke(Object obj) {
                                return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                            }
                        };
                        mVarA3.G(objN12);
                    }
                    Function0<Unit> function41110 = function19;
                    function36 = (Function1) objN12;
                    function41 = function41110;
                } else {
                    function41 = function19;
                    function36 = function7;
                }
                if (i20 != 0) {
                    objN11 = mVarA3.N();
                    if (objN11 == n1.m.a.a()) {
                        objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN11);
                    }
                    Function0<Unit> function41111 = function20;
                    function37 = (Function0) objN11;
                    function42 = function41111;
                } else {
                    function42 = function20;
                    function37 = function8;
                }
                if (i23 != 0) {
                    objN10 = mVarA3.N();
                    if (objN10 == n1.m.a.a()) {
                        objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN10);
                    }
                    function24 = (Function0) objN10;
                } else {
                    function24 = function9;
                }
                if (i26 != 0) {
                    objN9 = mVarA3.N();
                    if (objN9 == n1.m.a.a()) {
                        objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN9);
                    }
                    function25 = (Function0) objN9;
                } else {
                    function25 = function10;
                }
                if (i29 != 0) {
                    objN8 = mVarA3.N();
                    if (objN8 == n1.m.a.a()) {
                        objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN8);
                    }
                    function38 = (Function0) objN8;
                } else {
                    function38 = function11;
                }
                if (i32 != 0) {
                    objN7 = mVarA3.N();
                    if (objN7 == n1.m.a.a()) {
                        objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    function26 = (Function0) objN7;
                } else {
                    function26 = function12;
                }
                if (i34 != 0) {
                    objN6 = mVarA3.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    function27 = (Function0) objN6;
                    i47 = i42;
                } else {
                    i47 = i42;
                    function27 = function13;
                }
                if (i36 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function43 = (Function0) objN5;
                } else {
                    function43 = function14;
                }
                if (i38 != 0) {
                    objN4 = mVarA3.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    function29 = (Function0) objN4;
                } else {
                    function29 = function15;
                }
                if (i40 != 0) {
                    objN3 = mVarA3.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    function30 = (Function0) objN3;
                } else {
                    function30 = function16;
                }
                if (i47 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function31 = (Function0) objN2;
                } else {
                    function31 = function17;
                }
                if (i45 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function32 = (Function0) objN;
                } else {
                    function32 = function18;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
                }
                if (mediaDetailPageUiState.isLoading()) {
                    mVarA3.s(-1181879235);
                    LoaderKt.DisneyLoader(mVarA3, 0);
                    mVarA3.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    w3VarC2 = mVarA3.C();
                    if (w3VarC2 != null) {
                        return;
                    }
                    final Function0 function41112 = function41;
                    final Function0 function41113 = function42;
                    function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                        public final Object invoke(Object obj, Object obj2) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function41112, function41113, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                    w3Var = w3VarC2;
                } else {
                    function45 = function43;
                    mVarA3.s(-1187974486);
                    mVarA3.q();
                    final Function0 function512 = function42;
                    if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                        function44 = function41;
                        z2 = true;
                    } else {
                        function44 = function41;
                        z2 = false;
                    }
                    mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                    z3 = z2;
                    int i415 = i5;
                    final Function0 function513 = function40;
                    androidx.compose.ui.e eVarD8 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    aVar = b2.e.a;
                    x2.d0 d0VarI7 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF13 = mVarA3.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarD8);
                    z2.g.a aVar15 = z2.g.k0;
                    androidx.compose.ui.e eVar11 = eVar4;
                    function0A = aVar15.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI7, aVar15.e());
                    z4.b(mVarA, i0VarF13, aVar15.g());
                    function2B = aVar15.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE13, aVar15.f());
                    wVar = androidx.compose.foundation.layout.w.a;
                    if (z3) {
                        z4 = true;
                        eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                    } else {
                        z4 = true;
                        eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    }
                    function34 = function512;
                    MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function512, function513, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                    mVar2 = mVarA3;
                    if (mediaDetailPageUiState.isChromeVisible()) {
                        mVar2.s(-975999407);
                        CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                    } else {
                        mVar2.s(-983948272);
                    }
                    mVar2.q();
                    if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                        mVar2.s(-975721337);
                        androidx.compose.ui.e.a aVar16 = androidx.compose.ui.e.a;
                        if (z3) {
                            eVarO = aVar.m();
                        } else {
                            eVarO = aVar.o();
                        }
                        eVarH = wVar.h(aVar16, eVarO);
                        if (z3) {
                            eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                        } else {
                            eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                        }
                        DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                    } else {
                        mVar2.s(-983948272);
                    }
                    mVar2.q();
                    aVar2 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH9 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                    x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                    iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                    n1.i0 i0VarF14 = mVar2.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVar2, eVarH9);
                    function0A2 = aVar15.a();
                    if (mVar2.B() == null) {
                        n1.h.d();
                    }
                    mVar2.k();
                    if (mVar2.z()) {
                        mVar2.T(function0A2);
                    } else {
                        mVar2.g();
                    }
                    mVarA2 = z4.a(mVar2);
                    z4.b(mVarA2, d0VarA7, aVar15.e());
                    z4.b(mVarA2, i0VarF14, aVar15.g());
                    function2B2 = aVar15.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE14, aVar15.f());
                    g0Var = androidx.compose.foundation.layout.g0.a;
                    if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO) {
                        mVar2.s(1867457190);
                    } else {
                        mVar2.s(1867457190);
                    }
                    mVar2.q();
                    if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                        mVar2.s(1877354932);
                        if (z3) {
                            mVar2.s(1877406020);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVar2.q();
                        } else {
                            mVar2.s(1877852420);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVar2.q();
                        }
                        DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                        mVar2.q();
                    } else {
                        if (mediaDetailPageUiState.isChromeVisible()) {
                            mVar2.s(1878292961);
                            CtaButtonRowUiState ctaButtonRowState7 = mediaDetailPageUiState.getCtaButtonRowState();
                            if (z3) {
                                ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                            } else {
                                ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                            }
                            CtaButtonRowKt.CtaButtonRow(ctaButtonRowState7, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                        } else {
                            mVar2.s(1867457190);
                        }
                        mVar2.q();
                    }
                    mVar2.i();
                    mVar2.i();
                    if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                        mVar2.s(-1176664694);
                        int i57 = i43 << 6;
                        DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i57 & 896) | (i57 & 7168), 0);
                    } else {
                        mVar2.s(-1187974486);
                    }
                    mVar2.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function33 = function44;
                    eVar3 = eVar11;
                    function35 = function513;
                    function28 = function45;
                }
                w3Var.a(function39);
            }
            mVar2 = mVarA3;
            mVar2.n();
            function22 = function5;
            function23 = function6;
            function24 = function9;
            function25 = function10;
            function26 = function12;
            function27 = function13;
            function28 = function14;
            function29 = function15;
            function30 = function16;
            function31 = function17;
            function32 = function18;
            eVar3 = eVar2;
            function33 = function19;
            function34 = function20;
            function35 = function21;
            function36 = function7;
            function37 = function8;
            function38 = function11;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                    public final Object invoke(Object obj, Object obj2) {
                        return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3Var = w3VarC;
                w3Var.a(function39);
            }
        }
        i30 = i28 | 24576;
        i32 = i4 & 32768;
        if (i32 != 0) {
            i30 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (mVarA3.P(function12)) {
                i33 = 131072;
            } else {
                i33 = 65536;
            }
            i30 |= i33;
        }
        i34 = i4 & 65536;
        if (i34 != 0) {
            i30 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (mVarA3.P(function13)) {
                i35 = 1048576;
            } else {
                i35 = 524288;
            }
            i30 |= i35;
        }
        i36 = i4 & 131072;
        if (i36 != 0) {
            i30 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (mVarA3.P(function14)) {
                i37 = 8388608;
            } else {
                i37 = 4194304;
            }
            i30 |= i37;
        }
        i38 = i4 & 262144;
        if (i38 != 0) {
            i30 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (mVarA3.P(function15)) {
                i39 = 67108864;
            } else {
                i39 = 33554432;
            }
            i30 |= i39;
        }
        i40 = i4 & 524288;
        if (i40 == 0) {
            i30 |= i15;
        } else if ((i2 & 805306368) == 0) {
            if (mVarA3.P(function16)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i30 |= i15;
        }
        i41 = i30;
        i42 = i4 & 1048576;
        if (i42 != 0) {
            i43 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (mVarA3.P(function17)) {
                i44 = 4;
            } else {
                i44 = 2;
            }
            i43 = i3 | i44;
        } else {
            i43 = i3;
        }
        i45 = i4 & 2097152;
        if (i45 != 0) {
            i43 |= 48;
        } else if ((i3 & 48) == 0) {
            if (mVarA3.P(function18)) {
                i46 = 32;
            } else {
                i46 = 16;
            }
            i43 |= i46;
        }
        if ((i5 & 306783379) != 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (mVarA3.e(z, i5 & 1)) {
            if (i48 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i6 != 0) {
                objN17 = mVarA3.N();
                if (objN17 == n1.m.a.a()) {
                    objN17 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN17);
                }
                function19 = (Function0) objN17;
            }
            if (i8 != 0) {
                objN16 = mVarA3.N();
                if (objN16 == n1.m.a.a()) {
                    objN16 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN16);
                }
                function20 = (Function0) objN16;
            }
            if (i10 != 0) {
                objN15 = mVarA3.N();
                if (objN15 == n1.m.a.a()) {
                    objN15 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN15);
                }
                function40 = (Function0) objN15;
            } else {
                function40 = function21;
            }
            if (i12 != 0) {
                objN14 = mVarA3.N();
                if (objN14 == n1.m.a.a()) {
                    objN14 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN14);
                }
                function22 = (Function0) objN14;
            } else {
                function22 = function5;
            }
            if (i14 != 0) {
                objN13 = mVarA3.N();
                if (objN13 == n1.m.a.a()) {
                    objN13 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p1
                        public final Object invoke(Object obj) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$4$0(((Long) obj).longValue());
                        }
                    };
                    mVarA3.G(objN13);
                }
                function23 = (Function1) objN13;
            } else {
                function23 = function6;
            }
            if (i17 != 0) {
                objN12 = mVarA3.N();
                if (objN12 == n1.m.a.a()) {
                    objN12 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q1
                        public final Object invoke(Object obj) {
                            return MediaDetailPageKt.MediaDetailPage$lambda$5$0(((Long) obj).longValue());
                        }
                    };
                    mVarA3.G(objN12);
                }
                Function0<Unit> function41114 = function19;
                function36 = (Function1) objN12;
                function41 = function41114;
            } else {
                function41 = function19;
                function36 = function7;
            }
            if (i20 != 0) {
                objN11 = mVarA3.N();
                if (objN11 == n1.m.a.a()) {
                    objN11 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN11);
                }
                Function0<Unit> function41115 = function20;
                function37 = (Function0) objN11;
                function42 = function41115;
            } else {
                function42 = function20;
                function37 = function8;
            }
            if (i23 != 0) {
                objN10 = mVarA3.N();
                if (objN10 == n1.m.a.a()) {
                    objN10 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN10);
                }
                function24 = (Function0) objN10;
            } else {
                function24 = function9;
            }
            if (i26 != 0) {
                objN9 = mVarA3.N();
                if (objN9 == n1.m.a.a()) {
                    objN9 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN9);
                }
                function25 = (Function0) objN9;
            } else {
                function25 = function10;
            }
            if (i29 != 0) {
                objN8 = mVarA3.N();
                if (objN8 == n1.m.a.a()) {
                    objN8 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN8);
                }
                function38 = (Function0) objN8;
            } else {
                function38 = function11;
            }
            if (i32 != 0) {
                objN7 = mVarA3.N();
                if (objN7 == n1.m.a.a()) {
                    objN7 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN7);
                }
                function26 = (Function0) objN7;
            } else {
                function26 = function12;
            }
            if (i34 != 0) {
                objN6 = mVarA3.N();
                if (objN6 == n1.m.a.a()) {
                    objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN6);
                }
                function27 = (Function0) objN6;
                i47 = i42;
            } else {
                i47 = i42;
                function27 = function13;
            }
            if (i36 != 0) {
                objN5 = mVarA3.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN5);
                }
                function43 = (Function0) objN5;
            } else {
                function43 = function14;
            }
            if (i38 != 0) {
                objN4 = mVarA3.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN4);
                }
                function29 = (Function0) objN4;
            } else {
                function29 = function15;
            }
            if (i40 != 0) {
                objN3 = mVarA3.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN3);
                }
                function30 = (Function0) objN3;
            } else {
                function30 = function16;
            }
            if (i47 != 0) {
                objN2 = mVarA3.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN2);
                }
                function31 = (Function0) objN2;
            } else {
                function31 = function17;
            }
            if (i45 != 0) {
                objN = mVarA3.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN);
                }
                function32 = (Function0) objN;
            } else {
                function32 = function18;
            }
            if (n1.w.P()) {
                n1.w.Y(-1137829032, i5, i41, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage (MediaDetailPage.kt:109)");
            }
            if (mediaDetailPageUiState.isLoading()) {
                mVarA3.s(-1181879235);
                LoaderKt.DisneyLoader(mVarA3, 0);
                mVarA3.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                w3VarC2 = mVarA3.C();
                if (w3VarC2 != null) {
                    return;
                }
                final Function0 function41116 = function41;
                final Function0 function41117 = function42;
                function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i1
                    public final Object invoke(Object obj, Object obj2) {
                        return MediaDetailPageKt.MediaDetailPage$lambda$17(mediaDetailPageUiState, exoPlayer, function3, function2, eVar4, function41116, function41117, function40, function22, function23, function36, function37, function24, function25, function38, function26, function27, function43, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3Var = w3VarC2;
            } else {
                function45 = function43;
                mVarA3.s(-1187974486);
                mVarA3.q();
                final Function0 function514 = function42;
                if (((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).orientation == 2) {
                    function44 = function41;
                    z2 = true;
                } else {
                    function44 = function41;
                    z2 = false;
                }
                mediaDetailPageDimensions = mediaDetailPageDimensions(z2, mVarA3, 0);
                z3 = z2;
                int i416 = i5;
                final Function0 function515 = function40;
                androidx.compose.ui.e eVarD9 = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_DETAIL_PAGE), e3.a.a(R.color.pp_media_detail_background, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                aVar = b2.e.a;
                x2.d0 d0VarI8 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF15 = mVarA3.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA3, eVarD9);
                z2.g.a aVar17 = z2.g.k0;
                androidx.compose.ui.e eVar12 = eVar4;
                function0A = aVar17.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI8, aVar17.e());
                z4.b(mVarA, i0VarF15, aVar17.g());
                function2B = aVar17.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE15, aVar17.f());
                wVar = androidx.compose.foundation.layout.w.a;
                if (z3) {
                    z4 = true;
                    eVarF = wVar.h(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), aVar.e());
                } else {
                    z4 = true;
                    eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                }
                function34 = function514;
                MediaPageKt.MediaPage(mediaDetailPageUiState.getMediaType(), v1.v.e(-1685776766, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MediaDetailPageKt.MediaDetailPage$lambda$18$0(function44, function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA3, 54), v1.v.e(771708227, z4, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MediaDetailPageKt.MediaDetailPage$lambda$18$1(function44, mediaDetailPageUiState, exoPlayer, function514, function515, function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA3, 54), eVarF, null, mVarA3, 432, 16);
                mVar2 = mVarA3;
                if (mediaDetailPageUiState.isChromeVisible()) {
                    mVar2.s(-975999407);
                    CloseButtonKt.CloseButton(androidx.compose.foundation.layout.p2.n(wVar.h(androidx.compose.ui.e.a, aVar.o()), mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function37, mVar2, i41 & 112, 0);
                } else {
                    mVar2.s(-983948272);
                }
                mVar2.q();
                if (mediaDetailPageUiState.getShowDownloadCompleteToast()) {
                    mVar2.s(-975721337);
                    androidx.compose.ui.e.a aVar18 = androidx.compose.ui.e.a;
                    if (z3) {
                        eVarO = aVar.m();
                    } else {
                        eVarO = aVar.o();
                    }
                    eVarH = wVar.h(aVar18, eVarO);
                    if (z3) {
                        eVarH2 = androidx.compose.foundation.layout.i3.w(eVarH, mediaDetailPageDimensions.mo290getToastWidthD9Ej5fM());
                    } else {
                        eVarH2 = androidx.compose.foundation.layout.i3.h(eVarH, 0.0f, 1, (Object) null);
                    }
                    DownloadCompleteToastKt.DownloadCompleteToast(androidx.compose.foundation.layout.p2.n(eVarH2, mediaDetailPageDimensions.mo286getChromeMarginD9Ej5fM()), function45, mVar2, (i41 >> 18) & 112, 0);
                } else {
                    mVar2.s(-983948272);
                }
                mVar2.q();
                aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH10 = androidx.compose.foundation.layout.i3.h(wVar.h(aVar2, aVar.b()), 0.0f, 1, (Object) null);
                x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.k(), mVar2, 0);
                iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF16 = mVar2.f();
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVar2, eVarH10);
                function0A2 = aVar17.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A2);
                } else {
                    mVar2.g();
                }
                mVarA2 = z4.a(mVar2);
                z4.b(mVarA2, d0VarA8, aVar17.e());
                z4.b(mVarA2, i0VarF16, aVar17.g());
                function2B2 = aVar17.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE16, aVar17.f());
                g0Var = androidx.compose.foundation.layout.g0.a;
                if (mediaDetailPageUiState.getMediaType() == MediaType.VIDEO) {
                    mVar2.s(1867457190);
                } else {
                    mVar2.s(1867457190);
                }
                mVar2.q();
                if (mediaDetailPageUiState.getDownloadProgressState() != null) {
                    mVar2.s(1877354932);
                    if (z3) {
                        mVar2.s(1877406020);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(g0Var.b(aVar2, aVar.g()), 0.0f, 0.0f, 0.0f, mediaDetailPageDimensions.mo287getDownloadProgressBottomPaddingD9Ej5fM(), 7, (Object) null), mediaDetailPageDimensions.mo289getDownloadProgressContainerWidthD9Ej5fM()), mediaDetailPageDimensions.mo288getDownloadProgressContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_cta_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVar2.q();
                    } else {
                        mVar2.s(1877852420);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), mediaDetailPageDimensions.mo285getButtonsContainerHeightD9Ej5fM()), e3.a.a(R.color.pp_media_detail_background, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVar2.q();
                    }
                    DownloadProgressKt.DownloadProgress(mediaDetailPageUiState.getDownloadProgressState(), eVarD, function27, mVar2, (i41 >> 12) & 896, 0);
                    mVar2.q();
                } else {
                    if (mediaDetailPageUiState.isChromeVisible()) {
                        mVar2.s(1878292961);
                        CtaButtonRowUiState ctaButtonRowState8 = mediaDetailPageUiState.getCtaButtonRowState();
                        if (z3) {
                            ctaButtonRowStyle = CtaButtonRowStyle.PILL;
                        } else {
                            ctaButtonRowStyle = CtaButtonRowStyle.STACKED;
                        }
                        CtaButtonRowKt.CtaButtonRow(ctaButtonRowState8, ctaButtonRowStyle, null, function24, function25, function38, function26, mVar2, (i41 << 3) & 4193280, 4);
                    } else {
                        mVar2.s(1867457190);
                    }
                    mVar2.q();
                }
                mVar2.i();
                mVar2.i();
                if (mediaDetailPageUiState.getShowDownloadResolutionDialog()) {
                    mVar2.s(-1176664694);
                    int i58 = i43 << 6;
                    DownloadResolutionPromptKt.DownloadResolutionDialog(function29, function30, function31, function32, mVar2, ((i41 >> 24) & 126) | (i58 & 896) | (i58 & 7168), 0);
                } else {
                    mVar2.s(-1187974486);
                }
                mVar2.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function33 = function44;
                eVar3 = eVar12;
                function35 = function515;
                function28 = function45;
            }
            w3Var.a(function39);
        }
        mVar2 = mVarA3;
        mVar2.n();
        function22 = function5;
        function23 = function6;
        function24 = function9;
        function25 = function10;
        function26 = function12;
        function27 = function13;
        function28 = function14;
        function29 = function15;
        function30 = function16;
        function31 = function17;
        function32 = function18;
        eVar3 = eVar2;
        function33 = function19;
        function34 = function20;
        function35 = function21;
        function36 = function7;
        function37 = function8;
        function38 = function11;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            function39 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m1
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailPageKt.MediaDetailPage$lambda$19(mediaDetailPageUiState, exoPlayer, function3, function2, eVar3, function33, function34, function35, function22, function23, function36, function37, function24, function25, function38, function26, function27, function28, function29, function30, function31, function32, i, i2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            };
            w3Var = w3VarC;
            w3Var.a(function39);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$17(MediaDetailPageUiState mediaDetailPageUiState, ExoPlayer exoPlayer, Function3 function3, Function2 function2, androidx.compose.ui.e eVar, Function0 function0, Function0 function1, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function0 function8, Function0 function9, Function0 function10, Function0 function11, Function0 function12, Function0 function13, Function0 function14, Function0 function15, Function0 function16, Function0 function17, Function0 function18, int i, int i2, int i3, int i4, n1.m mVar, int i5) {
        MediaDetailPage(mediaDetailPageUiState, exoPlayer, function3, function2, eVar, function0, function1, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, mVar, n1.b3.a(i | 1), n1.b3.a(i2), n1.b3.a(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$18$0(Function0 function0, final Function3 function3, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(vVar, "$this$MediaPage");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1685776766, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage.<anonymous>.<anonymous> (MediaDetailPage.kt:134)");
            }
            ZoomableImageKt.ZoomableImage(androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), null, function0, v1.v.e(-979582087, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MediaDetailPageKt.MediaDetailPage$lambda$18$0$0(function3, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 3078, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$18$0$0(Function3 function3, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(vVar, "$this$ZoomableImage");
        if ((i & 6) == 0) {
            i |= mVar.changed(vVar) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-979582087, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage.<anonymous>.<anonymous>.<anonymous> (MediaDetailPage.kt:135)");
            }
            function3.invoke(vVar, mVar, Integer.valueOf(i & 14));
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$18$1(Function0 function0, MediaDetailPageUiState mediaDetailPageUiState, ExoPlayer exoPlayer, Function0 function1, Function0 function2, Function2 function3, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(vVar, "$this$MediaPage");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(771708227, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPage.<anonymous>.<anonymous> (MediaDetailPage.kt:139)");
            }
            final String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.viewer_show_full_video_accessibility, mVar, 0));
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(aVar, 0.0f, 1, (Object) null);
            boolean zChanged = mVar.changed(strAsPhotoPassGlueText);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x1
                    public final Object invoke(Object obj) {
                        return MediaDetailPageKt.MediaDetailPage$lambda$18$1$0$0(strAsPhotoPassGlueText, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(g3.u.f(eVarF, false, (Function1) objN, 1, (Object) null), false, (String) null, (g3.j) null, (f0.m) null, function0, 15, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarJ);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            VideoPlaybackKt.VideoPlayback(exoPlayer, mediaDetailPageUiState.getVideoPlaybackState(), androidx.compose.foundation.layout.i3.f(aVar, 0.0f, 1, (Object) null), function1, function2, function3, mVar, 384, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$18$1$0$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$19(MediaDetailPageUiState mediaDetailPageUiState, ExoPlayer exoPlayer, Function3 function3, Function2 function2, androidx.compose.ui.e eVar, Function0 function0, Function0 function1, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function0 function8, Function0 function9, Function0 function10, Function0 function11, Function0 function12, Function0 function13, Function0 function14, Function0 function15, Function0 function16, Function0 function17, Function0 function18, int i, int i2, int i3, int i4, n1.m mVar, int i5) {
        MediaDetailPage(mediaDetailPageUiState, exoPlayer, function3, function2, eVar, function0, function1, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, mVar, n1.b3.a(i | 1), n1.b3.a(i2), n1.b3.a(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$4$0(long j) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPage$lambda$5$0(long j) {
        return Unit.INSTANCE;
    }

    private static final void MediaDetailPageLoadingPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-408156056);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-408156056, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageLoadingPreview (MediaDetailPage.kt:318)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$MediaDetailPageKt.INSTANCE.m242getLambda$854869987$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y1
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailPageKt.MediaDetailPageLoadingPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPageLoadingPreview$lambda$0(int i, n1.m mVar, int i2) {
        MediaDetailPageLoadingPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void MediaDetailPagePicturePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-58905114);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-58905114, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPagePicturePreview (MediaDetailPage.kt:282)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$MediaDetailPageKt.INSTANCE.m241getLambda$505619045$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h1
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailPageKt.MediaDetailPagePicturePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPagePicturePreview$lambda$0(int i, n1.m mVar, int i2) {
        MediaDetailPagePicturePreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void MediaDetailPageVideoDownloadingPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1265028345);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1265028345, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageVideoDownloadingPreview (MediaDetailPage.kt:299)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$MediaDetailPageKt.INSTANCE.m240getLambda$316081948$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s1
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailPageKt.MediaDetailPageVideoDownloadingPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailPageVideoDownloadingPreview$lambda$0(int i, n1.m mVar, int i2) {
        MediaDetailPageVideoDownloadingPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final MediaDetailPageDimensions mediaDetailPageDimensions(boolean z, n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-2054047188, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.mediaDetailPageDimensions (MediaDetailPage.kt:274)");
        }
        boolean z2 = (((i & 14) ^ 6) > 4 && mVar.t(z)) || (i & 6) == 4;
        Object objN = mVar.N();
        if (z2 || objN == n1.m.a.a()) {
            objN = z ? new MediaDetailPageLandscapeDimensions() : new MediaDetailPagePortraitDimensions();
            mVar.G(objN);
        }
        MediaDetailPageDimensions mediaDetailPageDimensions = (MediaDetailPageDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return mediaDetailPageDimensions;
    }
}
