package com.tangem.data.walletconnect.network.unichain

import com.tangem.blockchainsdk.utils.ExcludedBlockchains
import com.tangem.data.walletconnect.model.CAIP2
import com.tangem.data.walletconnect.network.unichain.WcUnichainNetwork.NamespaceConverter
import com.tangem.domain.models.wallet.UserWallet
import org.junit.Test
import org.junit.Assert.*

class WcUnichainNetworkTest {

    private val excludedBlockchains = ExcludedBlockchains(emptySet())
    private val namespaceConverter = NamespaceConverter(excludedBlockchains)

    @Test
    fun `test Unichain mainnet chainId mapping`() {
        val caip2 = CAIP2.fromRaw("eip155:130")
        assertNotNull("CAIP2 should be parsed correctly", caip2)
        
        val blockchain = namespaceConverter.toBlockchain(caip2!!)
        assertNotNull("Blockchain should be mapped for Unichain mainnet", blockchain)
        assertEquals("Should map to Ethereum blockchain", "Ethereum", blockchain!!.name)
    }

    @Test
    fun `test Unichain testnet chainId mapping`() {
        val caip2 = CAIP2.fromRaw("eip155:1301")
        assertNotNull("CAIP2 should be parsed correctly", caip2)
        
        val blockchain = namespaceConverter.toBlockchain(caip2!!)
        assertNotNull("Blockchain should be mapped for Unichain testnet", blockchain)
        assertEquals("Should map to Ethereum testnet blockchain", "EthereumTestnet", blockchain!!.name)
    }

    @Test
    fun `test unsupported chainId returns null`() {
        val caip2 = CAIP2.fromRaw("eip155:999")
        assertNotNull("CAIP2 should be parsed correctly", caip2)
        
        val blockchain = namespaceConverter.toBlockchain(caip2!!)
        assertNull("Unsupported chainId should return null", blockchain)
    }

    @Test
    fun `test wrong namespace returns null`() {
        val caip2 = CAIP2.fromRaw("bip122:000000000019d6689c085ae165831e93")
        assertNotNull("CAIP2 should be parsed correctly", caip2)
        
        val blockchain = namespaceConverter.toBlockchain(caip2!!)
        assertNull("Wrong namespace should return null", blockchain)
    }
}
