package com.tangem.data.walletconnect.network.unichain

/**
 * Configuration for Unichain WalletConnect support
 */
object WcUnichainConfig {
    
    /**
     * RPC mapping for Unichain networks
     */
    val rpcMap = mapOf(
        "eip155:130" to "https://mainnet.unichain.org",
        "eip155:1301" to "https://testnet.unichain.org"
    )
    
    /**
     * Supported chain IDs for Unichain
     */
    val supportedChainIds = setOf("eip155:130", "eip155:1301")
    
    /**
     * Chain metadata for Unichain networks
     */
    val chainMetadata = mapOf(
        "eip155:130" to ChainMetadata(
            chainId = 130,
            name = "Unichain",
            shortName = "Unichain",
            symbol = "UNI",
            rpc = "https://mainnet.unichain.org",
            explorer = "https://uniscan.xyz",
            isTestnet = false
        ),
        "eip155:1301" to ChainMetadata(
            chainId = 1301,
            name = "Unichain Testnet",
            shortName = "Unichain Testnet",
            symbol = "UNI",
            rpc = "https://testnet.unichain.org",
            explorer = "https://testnet.uniscan.xyz",
            isTestnet = true
        )
    )
}

/**
 * Metadata for a Unichain network
 */
data class ChainMetadata(
    val chainId: Int,
    val name: String,
    val shortName: String,
    val symbol: String,
    val rpc: String,
    val explorer: String,
    val isTestnet: Boolean
)
