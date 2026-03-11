# Experiment 11 – React API Data Fetching

A multi-page React application demonstrating three different data-fetching patterns using React Router, `fetch`, and `axios`.

## Features

| Route | Component | Description |
|---|---|---|
| `/` | Dashboard | Navigation links to all pages |
| `/local-users` | LocalUserList | Loads users from a local `public/users.json` file |
| `/users-api` | UserList | Fetches users from [JSONPlaceholder](https://jsonplaceholder.typicode.com/users) |
| `/fake-posts` | FakePostList | Fetches posts from [DummyJSON](https://dummyjson.com/posts) with dynamic user filter |

## Tech Stack

- React 19
- Vite 7
- React Router DOM v7
- Axios

## Getting Started

```bash
npm install
npm run dev
```

## Notes

- All data-fetching components include loading states, error messages, and retry buttons.
- The post filter in FakePostList dynamically generates user ID options from the API response.
