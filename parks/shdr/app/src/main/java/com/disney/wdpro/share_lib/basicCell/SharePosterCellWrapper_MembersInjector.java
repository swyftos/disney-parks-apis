package com.disney.wdpro.share_lib.basicCell;

import com.disney.wdpro.support.barcode.BarcodeImageGenerator;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SharePosterCellWrapper_MembersInjector implements MembersInjector {
    private final Provider<BarcodeImageGenerator> barcodeImageGeneratorProvider;

    public SharePosterCellWrapper_MembersInjector(Provider<BarcodeImageGenerator> provider) {
        this.barcodeImageGeneratorProvider = provider;
    }

    public static MembersInjector create(Provider<BarcodeImageGenerator> provider) {
        return new SharePosterCellWrapper_MembersInjector(provider);
    }

    public static void injectBarcodeImageGenerator(SharePosterCellWrapper sharePosterCellWrapper, BarcodeImageGenerator barcodeImageGenerator) {
        sharePosterCellWrapper.barcodeImageGenerator = barcodeImageGenerator;
    }

    public void injectMembers(SharePosterCellWrapper sharePosterCellWrapper) {
        injectBarcodeImageGenerator(sharePosterCellWrapper, this.barcodeImageGeneratorProvider.get());
    }
}
