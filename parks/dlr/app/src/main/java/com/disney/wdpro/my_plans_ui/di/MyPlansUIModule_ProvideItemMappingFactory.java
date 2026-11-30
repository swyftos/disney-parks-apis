package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.my_plans_ui.util.ItemMappingImpl;
import com.disney.wdpro.my_plans_ui.util.ItemsMapping;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideItemMappingFactory implements tk0.e<ItemsMapping> {
    private final j<ItemMappingImpl> itemMappingProvider;
    private final MyPlansUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MyPlansUIModule_ProvideItemMappingFactory(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<ItemMappingImpl> jVar2) {
        this.module = myPlansUIModule;
        this.proxyFactoryProvider = jVar;
        this.itemMappingProvider = jVar2;
    }

    public static MyPlansUIModule_ProvideItemMappingFactory create(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<ItemMappingImpl> jVar2) {
        return new MyPlansUIModule_ProvideItemMappingFactory(myPlansUIModule, jVar, jVar2);
    }

    public static ItemsMapping provideItemMapping(MyPlansUIModule myPlansUIModule, ProxyFactory proxyFactory, ItemMappingImpl itemMappingImpl) {
        return (ItemsMapping) i.e(myPlansUIModule.provideItemMapping(proxyFactory, itemMappingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItemsMapping m260get() {
        return provideItemMapping(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ItemMappingImpl) this.itemMappingProvider.get());
    }
}
