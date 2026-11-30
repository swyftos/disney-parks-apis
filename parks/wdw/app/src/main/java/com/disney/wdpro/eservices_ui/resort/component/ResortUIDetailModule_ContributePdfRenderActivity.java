package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.pdf.PdfRenderActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributePdfRenderActivity {

    public interface PdfRenderActivitySubcomponent extends b<PdfRenderActivity> {

        public interface Factory extends b.a<PdfRenderActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributePdfRenderActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PdfRenderActivitySubcomponent.Factory factory);
}
