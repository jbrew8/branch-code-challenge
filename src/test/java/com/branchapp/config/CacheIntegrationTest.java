//package com.branchapp.config;
//
//import com.branchapp.service.GithubApiService;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
//import org.springframework.boot.autoconfigure.cache.CacheAutoConfiguration;
//import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.cache.CacheManager;
//import org.springframework.cache.annotation.EnableCaching;
//import org.springframework.context.annotation.Import;
//import org.springframework.test.context.junit.jupiter.SpringExtension;
//
//@Import({ CacheConfig.class, GithubApiService.class})
//@ExtendWith(SpringExtension.class)
//@EnableCaching
//@ImportAutoConfiguration(classes = {
//        CacheAutoConfiguration.class,
//        RedisAutoConfiguration.class
//})
//public class CacheIntegrationTest {
//
////    @MockBean
////    private ItemRepository mockItemRepository;
//
//    @Autowired
//    private GithubApiService itemService;
//
//    @Autowired
//    private CacheManager cacheManager;
//
//    @Test
//    void givenRedisCaching_whenFindItemById_thenItemReturnedFromCache() {
////        Item anItem = new Item(AN_ID, A_DESCRIPTION);
////        given(mockItemRepository.findById(AN_ID))
////                .willReturn(Optional.of(anItem));
////
////        Item itemCacheMiss = itemService.getItemForId(AN_ID);
////        Item itemCacheHit = itemService.getItemForId(AN_ID);
////
////        assertThat(itemCacheMiss).isEqualTo(anItem);
////        assertThat(itemCacheHit).isEqualTo(anItem);
////
////        verify(mockItemRepository, times(1)).findById(AN_ID);
////        assertThat(itemFromCache()).isEqualTo(anItem);
//    }
//}
