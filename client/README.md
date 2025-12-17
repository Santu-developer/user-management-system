# Client - User Management System (Frontend)

React-based frontend for the User Management System with modern tooling and styling.

## 🛠️ Tech Stack

- **React 19.2.0** - UI library
- **Vite 7.2.4** - Lightning-fast build tool
- **Tailwind CSS 4.1.18** - Utility-first CSS framework
- **ESLint** - Code quality & linting
- **PostCSS & Autoprefixer** - CSS processing

## 📋 Prerequisites

- Node.js (v18 or higher)
- npm or yarn

## 🚀 Getting Started

### Installation

```bash
# Install dependencies
npm install
```

### Development

```bash
# Start dev server (http://localhost:5173)
npm run dev
```

### Build

```bash
# Build for production
npm run build

# Preview production build
npm run preview
```

### Linting

```bash
# Run ESLint
npm run lint
```

## 📁 Project Structure

```
client/
├── public/              # Static assets
├── src/
│   ├── assets/         # Images, icons, etc.
│   ├── App.jsx         # Main App component
│   ├── App.css         # App styles
│   ├── main.jsx        # Entry point
│   └── index.css       # Global styles + Tailwind
├── index.html          # HTML template
├── vite.config.js      # Vite configuration
├── tailwind.config.js  # Tailwind configuration
├── postcss.config.js   # PostCSS configuration
└── eslint.config.js    # ESLint configuration
```

## 🎨 Tailwind CSS

Tailwind CSS is configured and ready to use. Simply add utility classes to your components:

```jsx
<div className="bg-blue-500 text-white p-4 rounded-lg shadow-md">
  Hello Tailwind!
</div>
```

## 🔗 API Integration

Configure the backend API URL in your environment:

```javascript
// Example API configuration
const API_BASE_URL = 'http://localhost:8080/api';
```

## 📝 Available Vite Plugins

- **[@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react)** - Uses Babel for Fast Refresh

## 🔧 Configuration Files

- `vite.config.js` - Vite build & dev server config
- `tailwind.config.js` - Tailwind CSS customization
- `postcss.config.js` - PostCSS plugins (Tailwind, Autoprefixer)
- `eslint.config.js` - ESLint rules & plugins

## 🌐 Environment Variables

Create a `.env` file in the client directory:

```env
VITE_API_URL=http://localhost:8080
```

Access in code:
```javascript
const apiUrl = import.meta.env.VITE_API_URL;
```

## 📦 Dependencies

### Main Dependencies
- `react` - Core React library
- `react-dom` - React DOM rendering

### Dev Dependencies
- `vite` - Build tool
- `tailwindcss` - CSS framework
- `autoprefixer` - CSS vendor prefixes
- `postcss` - CSS processing
- `eslint` - Linting
- `@vitejs/plugin-react` - React support for Vite

## 🚀 Deployment

Build and deploy the `dist/` folder to your hosting service:

```bash
npm run build
# Deploy the dist/ folder
```

## 🔙 Back to Main

See [main README](../README.md) for full project documentation.
