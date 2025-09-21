# Unichain WalletConnect Support

This document describes the implementation of Unichain mainnet support for WalletConnect in the Tangem Android app.

## Overview

Unichain is an EVM-compatible blockchain with:
- Mainnet ChainId: 130 (CAIP: `eip155:130`)
- Testnet ChainId: 1301 (CAIP: `eip155:1301`)
- RPC Endpoint: `https://mainnet.unichain.org`
- Testnet RPC: `https://testnet.unichain.org`
- Explorer: `https://uniscan.xyz`

## Implementation Details

### 1. Custom Unichain Network Handler

**File**: `data/wallet-connect/src/main/kotlin/com/tangem/data/walletconnect/network/unichain/WcUnichainNetwork.kt`

- Implements `WcRequestToUseCaseConverter` for Unichain-specific WalletConnect requests
- Uses Ethereum blockchain as base for EVM compatibility
- Handles chainId mapping: 130 → Ethereum, 1301 → EthereumTestnet
- Supports all standard Ethereum WalletConnect methods (sign, send, etc.)

### 2. Configuration

**File**: `data/wallet-connect/src/main/kotlin/com/tangem/data/walletconnect/network/unichain/WcUnichainConfig.kt`

- Defines RPC mappings for mainnet and testnet
- Provides chain metadata including names, symbols, and explorer URLs
- Centralized configuration for easy maintenance

### 3. Dependency Injection

**File**: `data/wallet-connect/src/main/kotlin/com/tangem/data/walletconnect/di/WalletConnectDataModule.kt`

- Added Unichain network provider
- Added Unichain namespace converter
- Integrated with existing WalletConnect infrastructure

### 4. UI Resources

**Files**: 
- `core/res/src/main/res/values/strings.xml` - Added Unichain strings
- `core/res/src/main/res/drawable/ic_unichain.xml` - Added Unichain icon

## Key Features

### EVM Compatibility
- Uses existing Ethereum signing flow
- Supports all Ethereum WalletConnect methods
- Maintains compatibility with existing transaction signing

### ChainId Handling
- Maps Unichain chainId 130 to Ethereum blockchain
- Maps Unichain testnet chainId 1301 to EthereumTestnet blockchain
- Ensures proper transaction signing with correct chainId

### RPC Integration
- Configurable RPC endpoints
- Support for both mainnet and testnet
- Easy to update endpoints if needed

## Testing

**File**: `data/wallet-connect/src/test/kotlin/com/tangem/data/walletconnect/network/unichain/WcUnichainNetworkTest.kt`

- Unit tests for chainId mapping
- Tests for namespace conversion
- Validation of supported/unsupported chains

## Usage

### For Developers

1. **Adding Unichain to WalletConnect sessions**:
   ```kotlin
   val requiredNamespaces = mapOf(
       "eip155" to listOf("eip155:130") // Unichain mainnet
   )
   ```

2. **RPC Configuration**:
   ```kotlin
   val rpcMap = mapOf(
       "eip155:130" to "https://mainnet.unichain.org"
   )
   ```

### For Users

1. **Connecting to Unichain dApps**:
   - Scan WalletConnect QR code from Unichain dApp
   - App will automatically detect Unichain network
   - Approve connection to start using dApp

2. **Supported Operations**:
   - Sign transactions
   - Send transactions
   - Sign messages
   - Sign typed data
   - Add/switch networks

## Configuration

### RPC Endpoints
- Mainnet: `https://mainnet.unichain.org`
- Testnet: `https://testnet.unichain.org`

### Chain Metadata
- **Mainnet**: ChainId 130, Symbol UNI, Explorer uniscan.xyz
- **Testnet**: ChainId 1301, Symbol UNI, Explorer testnet.uniscan.xyz

## Future Enhancements

1. **Custom Blockchain SDK Support**: Add native Unichain support to blockchain SDK
2. **Enhanced UI**: Add Unichain-specific UI elements and branding
3. **Advanced Features**: Support for Unichain-specific features as they become available

## Troubleshooting

### Common Issues

1. **Connection Failed**: Ensure RPC endpoint is accessible
2. **Transaction Failed**: Verify chainId is correctly set to 130
3. **Unsupported Chain**: Check that Unichain is properly configured in WalletConnect

### Debug Information

- Check logs for chainId mapping
- Verify RPC endpoint connectivity
- Ensure proper namespace configuration

## Security Considerations

- RPC endpoints are configurable and can be updated
- All transactions are signed using existing Ethereum signing flow
- ChainId validation ensures transactions are sent to correct network

## Dependencies

- Tangem Blockchain SDK
- WalletConnect SDK
- Existing Ethereum transaction signing infrastructure

## Files Modified

1. `data/wallet-connect/src/main/kotlin/com/tangem/data/walletconnect/network/unichain/WcUnichainNetwork.kt` (new)
2. `data/wallet-connect/src/main/kotlin/com/tangem/data/walletconnect/network/unichain/WcUnichainConfig.kt` (new)
3. `data/wallet-connect/src/main/kotlin/com/tangem/data/walletconnect/di/WalletConnectDataModule.kt` (modified)
4. `core/res/src/main/res/values/strings.xml` (modified)
5. `core/res/src/main/res/drawable/ic_unichain.xml` (new)
6. `data/wallet-connect/src/test/kotlin/com/tangem/data/walletconnect/network/unichain/WcUnichainNetworkTest.kt` (new)

## Testing Instructions

1. **Unit Tests**: Run `./gradlew :data:walletconnect:test`
2. **Integration Tests**: Test WalletConnect connection with Unichain dApp
3. **Manual Testing**: 
   - Connect to Unichain dApp via WalletConnect
   - Test transaction signing
   - Verify chainId is correctly set to 130
   - Test both mainnet and testnet

## Conclusion

This implementation provides full WalletConnect support for Unichain while maintaining compatibility with existing Ethereum infrastructure. The solution is modular, testable, and easily maintainable.
