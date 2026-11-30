package com.disney.wdpro.dine.mvvm.guestpolicies;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesHtmlBuilder;", "", "<init>", "()V", "buildHtml", "", "policies", "", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel$Policy;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuestPoliciesHtmlBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestPoliciesHtmlBuilder.kt\ncom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesHtmlBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,29:1\n1849#2,3:30\n*S KotlinDebug\n*F\n+ 1 GuestPoliciesHtmlBuilder.kt\ncom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesHtmlBuilder\n*L\n23#1:30,3\n*E\n"})
public final class GuestPoliciesHtmlBuilder {

    @NotNull
    public static final GuestPoliciesHtmlBuilder INSTANCE = new GuestPoliciesHtmlBuilder();

    private GuestPoliciesHtmlBuilder() {
    }

    @NotNull
    public final String buildHtml(@NotNull List<GuestPoliciesModel.Policy> policies) {
        Intrinsics.checkNotNullParameter(policies, "policies");
        String str = "";
        for (GuestPoliciesModel.Policy policy : policies) {
            str = str + "<h3> " + policy.getCategory() + " </h3>\n<div align=\"justify\"> " + policy.getText() + " </div>\n";
        }
        return "\n            <html>\n                <head>\n                    <style type='text/css'>\n                        @font-face { font-family: 'TWDCFont-Light'; src: url('file:///android_asset/fonts/inspiretwdc_light.ttf') }\n                        @font-face { font-family: 'TWDCFont-Heavy'; src: url('file:///android_asset/fonts/inspiretwdc_heavy.ttf') }\n                        body { font-family: 'TWDCFont-Light'; font-size: 12pt; color: #253b56}\n                        h2 { font-family: 'TWDCFont-Heavy'; font-size: 15pt;}\n                        h3 { font-family: 'TWDCFont-Heavy'; font-size: 12pt;}\n                    </style>\n                </head>\n                <body>\n                " + ((Object) str) + "\n                </body>\n            </html>\n            ";
    }
}
