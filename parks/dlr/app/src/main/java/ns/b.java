package ns;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.Product;
import fu.ProductsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lns/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/z;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "Lfu/x;", "mapper", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "input", "a", "(Lfu/z;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductsResponseToProductsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductsResponseToProductsMapper.kt\ncom/disney/wdpro/hawkeye/domain/products/mapper/ProductsResponseToProductsListMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1617#2,9:19\n1869#2:28\n1870#2:30\n1626#2:31\n1#3:29\n*S KotlinDebug\n*F\n+ 1 ProductsResponseToProductsMapper.kt\ncom/disney/wdpro/hawkeye/domain/products/mapper/ProductsResponseToProductsListMapper\n*L\n14#1:19,9\n14#1:28\n14#1:30\n14#1:31\n14#1:29\n*E\n"})
public final class b implements ModelMapper<ProductsResponse, List<? extends HawkeyeProduct>> {

    @NotNull
    private final ModelMapper<Product, HawkeyeProduct> mapper;

    @Inject
    public b(@NotNull ModelMapper<Product, HawkeyeProduct> modelMapper) {
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.mapper = modelMapper;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<HawkeyeProduct> map(@NotNull ProductsResponse input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List<Product> listA = input.a();
        if (listA == null) {
            return CollectionsKt.emptyList();
        }
        ModelMapper<Product, HawkeyeProduct> modelMapper = this.mapper;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            HawkeyeProduct hawkeyeProduct = (HawkeyeProduct) modelMapper.map((Product) it.next());
            if (hawkeyeProduct != null) {
                arrayList.add(hawkeyeProduct);
            }
        }
        return arrayList;
    }
}
